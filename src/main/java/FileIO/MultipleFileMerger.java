
package FileIO;

import java.io.*;
import java.util.*;

public class MultipleFileMerger {

    public static void mergeFiles(
            List<String> sourceFiles,
            String destination) throws IOException {

        if (sourceFiles == null || sourceFiles.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one source file is required");
        }

        File destinationFile = new File(destination);

        // Prevent overwriting any source file
        String destinationPath =
                destinationFile.getCanonicalPath();

        for (String source : sourceFiles) {

            if (new File(source).getCanonicalPath()
                    .equals(destinationPath)) {

                throw new IllegalArgumentException(
                        "Destination cannot be a source file");
            }
        }

        // Validate all source files before creating output
        for (String source : sourceFiles) {

            if (!new File(source).isFile()) {
                throw new FileNotFoundException(
                        "Source file not found: " + source);
            }
        }

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(destination))) {

            for (int i = 0; i < sourceFiles.size(); i++) {

                try (BufferedReader reader =
                             new BufferedReader(
                                     new FileReader(
                                             sourceFiles.get(i)))) {

                    String line;

                    while ((line = reader.readLine()) != null) {

                        writer.write(line);
                        writer.newLine();
                    }
                }

                if (i < sourceFiles.size() - 1) {

                    writer.write("----------");
                    writer.newLine();
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {

        List<String> sources = Arrays.asList(
                "branch1.txt",
                "branch2.txt",
                "branch3.txt"
        );

        mergeFiles(sources, "combined_report.txt");

        System.out.println("Files merged successfully!");
    }
}
