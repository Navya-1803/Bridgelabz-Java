
package FileIO;

import java.io.*;

public class FileStatisticsAnalyzer {

    public static int[] analyzeFile(String fileName)
            throws IOException {

        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                lines++;

                characters += line.length();

                String trimmed = line.trim();

                if (!trimmed.isEmpty()) {

                    words += trimmed.split("\\s+").length;
                }
            }
        }

        return new int[]{lines, words, characters};
    }

    public static void main(String[] args) throws IOException {

        int[] statistics = analyzeFile("article.txt");

        System.out.println("===== FILE STATISTICS =====");

        System.out.println("Lines: " + statistics[0]);

        System.out.println("Words: " + statistics[1]);

        System.out.println("Characters: " + statistics[2]);
    }
}
