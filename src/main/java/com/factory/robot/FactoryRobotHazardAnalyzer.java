
package com.factory.robot;

import java.util.Scanner;
import com.factory.robot.auditor.RobotHazardAuditor;

/**
 * Main application for the Factory Robot Hazard Analyzer.
 *
 * UC5: Collects user inputs and delegates validation
 * and calculation to RobotHazardAuditor.
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Main entry point of the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Display the application title.
        System.out.println("Factory Robot Hazard Analyzer");

        // Create the input scanner.
        Scanner scanner = new Scanner(System.in);

        // Create the hazard auditor.
        RobotHazardAuditor auditor = new RobotHazardAuditor();

        // Collect the input parameters.
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        // Consume the remaining newline.
        scanner.nextLine();

        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.nextLine();

        try {

            // Delegate validation and calculation to the auditor.
            double hazardRisk = auditor.calculateHazardRisk(
                    armPrecision,
                    workerDensity,
                    machineryState
            );

            // Display the calculated risk.
            System.out.println(
                    "Robot Hazard Risk Score: " + hazardRisk);

        } catch (IllegalArgumentException exception) {

            // Display validation errors returned by the auditor.
            System.out.println(exception.getMessage());
        }

        // Release the scanner.
        scanner.close();
    }
}
