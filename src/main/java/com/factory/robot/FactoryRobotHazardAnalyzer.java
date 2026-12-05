package com.factory.robot;

import com.factory.robot.auditor.RobotHazardAuditor;
import com.factory.robot.exception.RobotSafetyException;
import java.util.InputMismatchException;
import java.util.Scanner;

/** Console application for evaluating a factory robot's hazard score. */
public final class FactoryRobotHazardAnalyzer {
    private FactoryRobotHazardAnalyzer() {
        // Prevent instantiation of this entry-point utility class.
    }

    /** Reads three inputs, delegates work to the auditor, and prints a result. */
    public static void main(String[] args) {
        RobotHazardAuditor auditor = new RobotHazardAuditor();
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                System.out.println("Enter Arm Precision (0.0 - 1.0):");
                double precision = scanner.nextDouble();

                System.out.println("Enter Worker Density (1 - 20):");
                int density = scanner.nextInt();
                scanner.nextLine(); // Consume the newline left by nextInt().

                System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
                String state = scanner.nextLine();

                // The auditor handles business rules and throws custom errors.
                double score = auditor.CalculateHazardRisk(precision, density, state);
                System.out.println("Robot Hazard Risk Score: " + score);
            } catch (RobotSafetyException exception) {
                // Display the message stored in the exception itself.
                System.out.println(exception.getMessage());
            } catch (InputMismatchException exception) {
                // Numeric parsing fails before domain validation can run.
                System.out.println("Error: Invalid numeric input");
            }
        }
    }
}
