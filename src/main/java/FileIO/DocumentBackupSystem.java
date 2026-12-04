
package FileIO;

import java.io.*;

public class DocumentBackupSystem {

    public static void createBackup(
            String source,
            String destination) throws IOException {

        File sourceFile = new File(source);

        if (!sourceFile.isFile()) {
            throw new FileNotFoundException(
                    "Source file does not exist");
        }

        if (sourceFile.getCanonicalPath().equals(
                new File(destination).getCanonicalPath())) {
            throw new IllegalArgumentException(
                    "Source and destination must be different");
        }

        try (FileInputStream input =
                     new FileInputStream(source);

             FileOutputStream output =
                     new FileOutputStream(destination)) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {

                output.write(buffer, 0, bytesRead);
            }
        }
    }

    public static void main(String[] args) throws IOException {

        String source = "document.txt";
        String destination = "document_backup.txt";

        createBackup(source, destination);

        System.out.println("Backup created successfully!");
    }
}
