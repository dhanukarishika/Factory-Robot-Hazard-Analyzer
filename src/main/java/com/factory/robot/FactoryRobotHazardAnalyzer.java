
package com.factory.robot;

import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer.
 *
 * UC2: Accepts robot safety inputs from the user
 * and displays the entered values.
 *
 * Input validation and hazard calculation
 * will be introduced in later use cases.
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

        // Create a Scanner to read user inputs.
        Scanner scanner = new Scanner(System.in);

        // Accept the robot arm precision.
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        // Accept the number of workers.
        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        // Clear the remaining newline character.
        scanner.nextLine();

        // Accept the machinery state.
        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.nextLine();

        // Display the entered input values.
        System.out.println("Arm Precision: " + armPrecision);
        System.out.println("Worker Density: " + workerDensity);
        System.out.println("Machinery State: " + machineryState);

        // Close the Scanner after reading inputs.
        scanner.close();
    }
}