
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class CorporateMeetingScheduler {

    static class Meeting {

        String title;
        LocalTime start;
        LocalTime end;

        Meeting(String title, String start, String end) {
            this.title = title;
            this.start = LocalTime.parse(start);
            this.end = LocalTime.parse(end);

            if (!this.end.isAfter(this.start)) {
                throw new IllegalArgumentException(
                        "Meeting end must be after start");
            }

            long minutes =
                    Duration.between(this.start, this.end).toMinutes();

            if (minutes < 15 || minutes > 480) {
                throw new IllegalArgumentException(
                        "Invalid meeting duration");
            }

            if (this.start.isBefore(LocalTime.of(9, 0))
                    || this.end.isAfter(LocalTime.of(18, 0))) {
                throw new IllegalArgumentException(
                        "Meeting outside working hours");
            }
        }
    }

    // Check whether two meetings overlap
    private static boolean overlaps(Meeting m1, Meeting m2) {

        return m1.start.isBefore(m2.end)
                && m2.start.isBefore(m1.end);
    }

    public static void scheduleMeeting(
            String employeeName,
            String meetingDate,
            List<Meeting> meetings,
            Meeting newMeeting) {

        List<Meeting> conflicts = new ArrayList<>();

        for (Meeting meeting : meetings) {

            if (overlaps(meeting, newMeeting)) {
                conflicts.add(meeting);
            }
        }

        System.out.println("\n========== MEETING SCHEDULER ==========");

        System.out.println("Employee: " + employeeName);
        System.out.println("Date: " + LocalDate.parse(meetingDate));
        System.out.println("New Meeting: " + newMeeting.title);
        System.out.println("Time: " + newMeeting.start
                + " - " + newMeeting.end);

        if (!conflicts.isEmpty()) {

            System.out.println("Status: CONFLICT DETECTED");

            System.out.println("\nConflicting Meetings:");

            for (Meeting meeting : conflicts) {
                System.out.println(meeting.title);
                System.out.println(meeting.start + " - " + meeting.end);
            }

            System.out.println("\nMeeting cannot be booked.");

        } else {

            meetings.add(newMeeting);

            System.out.println("Status: BOOKED");
            System.out.println("\nMeeting booked successfully.");
        }

        // Sort meetings chronologically
        meetings.sort(
                Comparator.comparing(meeting -> meeting.start)
        );

        System.out.println("\nComplete Schedule:");

        for (Meeting meeting : meetings) {
            System.out.println(meeting.title + " : "
                    + meeting.start + " - " + meeting.end);
        }

        // Calculate total scheduled duration
        long totalMinutes = 0;

        for (Meeting meeting : meetings) {
            totalMinutes += Duration.between(
                    meeting.start, meeting.end).toMinutes();
        }

        System.out.println("\nTotal Scheduled Duration: "
                + totalMinutes / 60 + " Hours "
                + totalMinutes % 60 + " Minutes");

        // Calculate free time slots
        System.out.println("\nFree Time Slots:");

        LocalTime current = LocalTime.of(9, 0);

        for (Meeting meeting : meetings) {

            if (current.isBefore(meeting.start)) {
                System.out.println(current + " - " + meeting.start);
            }

            if (meeting.end.isAfter(current)) {
                current = meeting.end;
            }
        }

        LocalTime closing = LocalTime.of(18, 0);

        if (current.isBefore(closing)) {
            System.out.println(current + " - " + closing);
        }

        System.out.println("=======================================");
    }

    public static void main(String[] args) {

        List<Meeting> meetings = new ArrayList<>();

        meetings.add(new Meeting(
                "Project Discussion", "10:00", "11:00"));

        meetings.add(new Meeting(
                "Client Review", "12:00", "13:00"));

        Meeting newMeeting = new Meeting(
                "Sprint Planning", "10:30", "11:30");

        scheduleMeeting(
                "Rahul",
                "2026-12-02",
                meetings,
                newMeeting
        );
    }
}
