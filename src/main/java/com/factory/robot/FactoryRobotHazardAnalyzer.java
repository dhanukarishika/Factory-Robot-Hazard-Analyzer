
package com.factory.robot;

import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer.
 *
 * UC3: Accepts robot safety parameters and calculates
 * the hazard risk score using the specified formula.
 *
 * This use case assumes all inputs are valid.
 * Input validation will be implemented in UC4.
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

        // Create Scanner to accept user inputs.
        Scanner scanner = new Scanner(System.in);

        // Read the robot arm precision.
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        // Read the worker density.
        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        // Consume the remaining newline character.
        scanner.nextLine();

        // Read the machinery state.
        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.nextLine();

        // Initialize the machinery risk factor.
        double machineRiskFactor = 0.0;

        // Determine the risk factor based on machinery state.
        // UC3 assumes the entered machinery state is valid.
        if (machineryState.equals("Worn")) {

            machineRiskFactor = 1.3;

        } else if (machineryState.equals("Faulty")) {

            machineRiskFactor = 2.0;

        } else if (machineryState.equals("Critical")) {

            machineRiskFactor = 3.0;
        }

        // Calculate the risk caused by reduced arm precision.
        double precisionRisk = (1.0 - armPrecision) * 15.0;

        // Calculate the risk based on worker density
        // and the machinery risk factor.
        double workerRisk = workerDensity * machineRiskFactor;

        // Calculate the total hazard risk score.
        double hazardRisk = precisionRisk + workerRisk;

        // Display the calculated hazard risk score.
        System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        // Close Scanner after reading inputs.
        scanner.close();
    }
}
