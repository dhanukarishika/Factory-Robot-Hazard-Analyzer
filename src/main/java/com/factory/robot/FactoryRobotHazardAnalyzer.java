
package com.factory.robot;

import java.util.Scanner;
import com.factory.robot.auditor.RobotHazardAuditor;
import com.factory.robot.exception.RobotSafetyException;

/**
 * Main application for Factory Robot Hazard Analyzer.
 *
 * UC6: Collects inputs, delegates hazard calculation,
 * and handles custom RobotSafetyException errors.
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Entry point for the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Display the application heading.
        System.out.println("Factory Robot Hazard Analyzer");

        // Create Scanner to collect console inputs.
        Scanner scanner = new Scanner(System.in);

        // Create the auditor responsible for validation.
        RobotHazardAuditor auditor = new RobotHazardAuditor();

        // Read the robot arm precision.
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        // Read the number of nearby workers.
        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        // Consume the newline after numeric input.
        scanner.nextLine();

        // Read the current machinery condition.
        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.nextLine();

        try {

            // Calculate risk using the auditor method.
            double hazardRisk = auditor.calculateHazardRisk(
                    armPrecision,
                    workerDensity,
                    machineryState
            );

            // Display the calculated hazard risk.
            System.out.println(
                    "Robot Hazard Risk Score: " + hazardRisk);

        } catch (RobotSafetyException exception) {

            // Print the message stored inside the exception.
            System.out.println(exception.getMessage());
        }

        // Close Scanner after processing the inputs.
        scanner.close();
    }
}
