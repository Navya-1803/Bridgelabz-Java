
import java.time.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SuspiciousLoginDetection {

    static class LoginRecord {
        String loginId;
        String userId;
        String ipAddress;
        LocalDateTime timestamp;
        String location;
        String status;
        String deviceId;

        LoginRecord(String loginId, String userId, String ipAddress,
                    String timestamp, String location,
                    String status, String deviceId) {

            this.loginId = loginId;
            this.userId = userId;
            this.ipAddress = ipAddress;
            this.timestamp = LocalDateTime.parse(timestamp);
            this.location = location;
            this.status = status;
            this.deviceId = deviceId;
        }
    }

    @FunctionalInterface
    interface LoginAnalyzer {
        List<String> analyze(List<LoginRecord> records);
    }

    public static void main(String[] args) {

        List<LoginRecord> records = Arrays.asList(
                new LoginRecord("L1", "U101", "10.0.0.1",
                        "2026-12-02T10:00:00", "Chennai", "FAILED", "D1"),

                new LoginRecord("L2", "U101", "10.0.0.1",
                        "2026-12-02T10:02:00", "Chennai", "FAILED", "D1"),

                new LoginRecord("L3", "U101", "10.0.0.1",
                        "2026-12-02T10:04:00", "Chennai", "FAILED", "D1"),

                new LoginRecord("L4", "U101", "10.0.0.1",
                        "2026-12-02T10:06:00", "Chennai", "FAILED", "D1"),

                new LoginRecord("L5", "U104", "10.0.0.2",
                        "2026-12-02T11:00:00", "Chennai", "SUCCESS", "D2"),

                new LoginRecord("L6", "U104", "10.0.0.3",
                        "2026-12-02T11:04:00", "Delhi", "SUCCESS", "D2"),

                new LoginRecord("L7", "U108", "10.0.0.4",
                        "2026-12-02T12:00:00", "Mumbai", "SUCCESS", "D1"),

                new LoginRecord("L8", "U108", "10.0.0.4",
                        "2026-12-02T12:05:00", "Mumbai", "SUCCESS", "D2"),

                new LoginRecord("L9", "U108", "10.0.0.4",
                        "2026-12-02T12:10:00", "Mumbai", "SUCCESS", "D3")
        );

        // Identify failed login records
        Predicate<LoginRecord> isFailed =
                r -> r.status.equals("FAILED");

        // Compare two successful logins from different locations
        BiPredicate<LoginRecord, LoginRecord> differentLocations =
                (r1, r2) ->
                        r1.status.equals("SUCCESS")
                                && r2.status.equals("SUCCESS")
                                && !r1.location.equals(r2.location)
                                && Duration.between(
                                r1.timestamp, r2.timestamp
                        ).toMinutes() <= 5;

        // Group records by user and sort each group
        Map<String, List<LoginRecord>> grouped =
                records.stream().collect(
                        Collectors.groupingBy(r -> r.userId)
                );

        grouped.values().forEach(list ->
                list.sort(Comparator.comparing(r -> r.timestamp)));

        // Analyze all users and return unique suspicious user IDs
        Function<List<LoginRecord>, Set<String>> suspiciousUsers =
                input -> {

                    Set<String> result = new LinkedHashSet<>();

                    grouped.forEach((userId, userRecords) -> {

                        boolean failedAttemptRule = false;
                        boolean locationRule = false;
                        boolean deviceRule = false;

                        for (int i = 0; i < userRecords.size(); i++) {

                            LoginRecord first = userRecords.get(i);

                            List<LoginRecord> window = userRecords.stream()
                                    .filter(r ->
                                            !r.timestamp.isBefore(first.timestamp)
                                                    && !r.timestamp.isAfter(
                                                    first.timestamp.plusMinutes(15)))
                                    .collect(Collectors.toList());

                            // More than 3 failed attempts in 10 minutes
                            long failedCount = window.stream()
                                    .filter(r -> isFailed.test(r))
                                    .filter(r -> !r.timestamp.isAfter(
                                            first.timestamp.plusMinutes(10)))
                                    .count();

                            if (failedCount > 3) {
                                failedAttemptRule = true;
                            }

                            // Different geographical locations in 5 minutes
                            for (LoginRecord r : window) {
                                if (differentLocations.test(first, r)) {
                                    locationRule = true;
                                }
                            }

                            // More than 2 distinct devices in 15 minutes
                            long distinctDevices = window.stream()
                                    .map(r -> r.deviceId)
                                    .distinct()
                                    .count();

                            if (distinctDevices > 2) {
                                deviceRule = true;
                            }
                        }

                        if (failedAttemptRule || locationRule || deviceRule) {
                            result.add(userId);

                            System.out.println("Security Alert: " + userId);

                            if (failedAttemptRule) {
                                System.out.println(
                                        "Reason: Multiple Failed Login Attempts");
                            }

                            if (locationRule) {
                                System.out.println(
                                        "Reason: Multiple Geographic Logins");
                            }

                            if (deviceRule) {
                                System.out.println(
                                        "Reason: Multiple Device Usage");
                            }

                            System.out.println();
                        }
                    });

                    return result;
                };

        // Custom analyzer combines the processing logic
        LoginAnalyzer analyzer = input ->
                new ArrayList<>(suspiciousUsers.apply(input));

        System.out.println("========== SECURITY REPORT ==========");

        List<String> alerts = analyzer.analyze(records);

        System.out.println("Suspicious Users: " + alerts);
    }
}
