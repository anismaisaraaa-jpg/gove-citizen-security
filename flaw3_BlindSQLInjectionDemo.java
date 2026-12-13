package flaw3;

import java.util.Scanner;

public class BlindSQLInjectionDemo {

    // Sample citizen records for demonstration
    static String[] citizenIDs = {
        "123456789012",
        "987654321098"
    };

    // Vulnerable Code (Before Improvement)
    public static boolean vulnerableVerifyCitizenStatus(
            String citizenId) {

        // Demonstration of unsafe SQL construction
        String sql =
            "SELECT * FROM citizens WHERE national_id = '"
            + citizenId + "'";

        System.out.println("SQL Query: " + sql);

        // Simulate database behaviour using sample records
        for (String id : citizenIDs) {
            if (id.equals(citizenId)) {
                return true;
            }
        }

        return false;
    }

    // Secure Code (After Improvement)
    public static boolean secureVerifyCitizenStatus(
            String citizenId) {

        // Input validation
        if (citizenId == null ||
            !citizenId.matches("[0-9]{12}")) {

            System.out.println(
                "Invalid citizen identification number."
            );

            return false;
        }

        // Simulate parameterized query
        System.out.println(
            "Prepared Statement: SELECT 1 FROM citizens WHERE national_id = ?"
        );

        // Search sample citizen records
        for (String id : citizenIDs) {
            if (id.equals(citizenId)) {
                return true;
            }
        }

        return false;
    }

    // Main Method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println(
            "BLIND SQL INJECTION DEMONSTRATION"
        );

        System.out.println(
            "================================="
        );

        System.out.print(
            "Enter Citizen National ID: "
        );

        String citizenId = input.nextLine();

        // Test Vulnerable Code
        System.out.println(
            "\n[VULNERABLE CODE - BEFORE IMPROVEMENT]"
        );

        boolean vulnerableResult =
            vulnerableVerifyCitizenStatus(citizenId);

        System.out.println(
            "Verification Result: " + vulnerableResult
        );

        // Test Secure Code
        System.out.println(
            "\n[SECURE CODE - AFTER IMPROVEMENT]"
        );

        boolean secureResult =
            secureVerifyCitizenStatus(citizenId);

        System.out.println(
            "Verification Result: " + secureResult
        );

        input.close();
    }
}

