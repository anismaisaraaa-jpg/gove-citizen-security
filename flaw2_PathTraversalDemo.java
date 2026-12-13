package flaw2;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class PathTraversalDemo {

    // Vulnerable Code (Before Fix)
    public static byte[] vulnerableDownload(String fileName)
            throws IOException {

        String directory = "documents";

        Path file = Paths.get(directory + "/" + fileName);

        return Files.readAllBytes(file);
    }

    // Secure Code (After Fix)
    public static byte[] secureDownload(String fileName)
            throws IOException {

        Path baseDirectory = Paths.get("documents")
                                  .toRealPath();

        // Validate filename
        if (fileName == null ||
            fileName.trim().isEmpty() ||
            fileName.contains("/") ||
            fileName.contains("\\") ||
            fileName.contains("..")) {

            throw new SecurityException(
                "Invalid document request"
            );
        }

        // Resolve the requested file
        Path requestedFile =
                baseDirectory.resolve(fileName).normalize();

        // Check authorised directory
        if (!requestedFile.startsWith(baseDirectory)) {

            throw new SecurityException(
                "Unauthorized file access"
            );
        }

        // Resolve actual file location
        requestedFile = requestedFile.toRealPath();

        if (!requestedFile.startsWith(baseDirectory)) {

            throw new SecurityException(
                "Unauthorized file access"
            );
        }

        // Check whether file exists
        if (!Files.isRegularFile(requestedFile)) {

            throw new SecurityException(
                "Document not found"
            );
        }

        return Files.readAllBytes(requestedFile);
    }

    // Main Method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("PATH TRAVERSAL DEMONSTRATION");
        System.out.println("----------------------------");

        System.out.print("Enter document filename: ");

        String fileName = input.nextLine();

        // Test Vulnerable Code
        System.out.println("\n[VULNERABLE CODE - BEFORE FIX]");

        try {

            byte[] data = vulnerableDownload(fileName);

            System.out.println(
                "File accessed successfully!"
            );

            System.out.println(
                "File size: " + data.length + " bytes"
            );

        } catch (Exception e) {

            System.out.println(
                "Error: " + e.getMessage()
            );
        }

        // Test Secure Code
        System.out.println("\n[SECURE CODE - AFTER FIX]");

        try {

            byte[] data = secureDownload(fileName);

            System.out.println(
                "File downloaded successfully!"
            );

            System.out.println(
                "File size: " + data.length + " bytes"
            );

        } catch (Exception e) {

            System.out.println(
                "Access denied: " + e.getMessage()
            );
        }

        input.close();
    }
}

