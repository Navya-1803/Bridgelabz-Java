
package FileIO;

import java.io.*;
import java.util.*;

public class TextFileSearchEngine {

    public static List<String> searchKeyword(
            String fileName,
            String keyword) throws IOException {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Search keyword cannot be empty");
        }

        List<String> results = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                if (line.toLowerCase().contains(
                        keyword.toLowerCase())) {

                    results.add(
                            "Line " + lineNumber + ": " + line);
                }
            }
        }

        return results;
    }

    public static void main(String[] args) throws IOException {

        String fileName = "company.txt";

        List<String> results =
                searchKeyword(fileName, "Java");

        System.out.println("===== SEARCH RESULTS =====");

        if (results.isEmpty()) {

            System.out.println("No matching records found.");

        } else {

            results.forEach(System.out::println);
        }
    }
}
