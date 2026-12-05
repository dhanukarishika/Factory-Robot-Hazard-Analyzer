
package com.factory.robot;

import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer.
 *
 * UC4: Validates robot safety parameters using
 * conditional statements before calculating risk.
 *
 * Custom exception handling will be introduced
 * in later use cases.
 */
public class FactoryRobotHazardAnalyzer {

    /**
     * Entry point of the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Display the application name.
        System.out.println("Factory Robot Hazard Analyzer");

        // Create Scanner to collect user inputs.
        Scanner scanner = new Scanner(System.in);

        // Read the robot arm precision.
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        // Read the number of workers.
        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        // Consume the remaining newline character.
        scanner.nextLine();

        // Read the machinery state.
        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.nextLine();

        // Validate arm precision before performing calculations.
        if (!Double.isFinite(armPrecision)
                || armPrecision < 0.0
                || armPrecision > 1.0) {

            System.out.println(
                    "Error: Arm precision must be 0.0-1.0");

        // Validate worker density within the permitted range.
        } else if (workerDensity < 1 || workerDensity > 20) {

            System.out.println(
                    "Error: Worker density must be 1-20");

        // Check if the machinery state is supported.
        } else if (!machineryState.equals("Worn")
                && !machineryState.equals("Faulty")
                && !machineryState.equals("Critical")) {

            System.out.println(
                    "Error: Unsupported machinery state");

        } else {

            // Initialize the machinery risk factor.
            double machineRiskFactor = 0.0;

            // Determine the risk factor for the machinery state.
            if (machineryState.equals("Worn")) {

                machineRiskFactor = 1.3;

            } else if (machineryState.equals("Faulty")) {

                machineRiskFactor = 2.0;

            } else if (machineryState.equals("Critical")) {

                machineRiskFactor = 3.0;
            }

            // Calculate the risk due to arm imprecision.
            double precisionRisk =
                    (1.0 - armPrecision) * 15.0;

            // Calculate the risk based on worker density.
            double workerRisk =
                    workerDensity * machineRiskFactor;

            // Calculate the total hazard risk score.
            double hazardRisk = precisionRisk + workerRisk;

            // Display the calculated hazard risk score.
            System.out.println(
                    "Robot Hazard Risk Score: " + hazardRisk);
        }

        // Close Scanner after processing inputs.
        scanner.close();
    }
}
