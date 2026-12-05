
package com.factory.robot.auditor;

/**
 * Handles input validation and hazard risk calculation.
 *
 * UC5: Separates the business logic from the
 * main application class.
 *
 * Custom exceptions will be introduced in UC6.
 */
public class RobotHazardAuditor {

    /**
     * Validates robot parameters and calculates
     * the corresponding hazard risk score.
     *
     * @param armPrecision precision of the robot arm
     * @param workerDensity number of nearby workers
     * @param machineryState current machinery condition
     * @return calculated hazard risk score
     * @throws IllegalArgumentException for invalid inputs
     */
    public double calculateHazardRisk(
            double armPrecision,
            int workerDensity,
            String machineryState) {

        // Validate arm precision.
        if (!Double.isFinite(armPrecision)
                || armPrecision < 0.0
                || armPrecision > 1.0) {

            throw new IllegalArgumentException(
                    "Error: Arm precision must be 0.0-1.0");
        }

        // Validate worker density.
        if (workerDensity < 1 || workerDensity > 20) {

            throw new IllegalArgumentException(
                    "Error: Worker density must be 1-20");
        }

        // Validate machinery state.
        if (!"Worn".equals(machineryState)
                && !"Faulty".equals(machineryState)
                && !"Critical".equals(machineryState)) {

            throw new IllegalArgumentException(
                    "Error: Unsupported machinery state");
        }

        // Determine the machinery risk factor.
        double machineRiskFactor;

        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;

        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;

        } else {
            machineRiskFactor = 3.0;
        }

        // Calculate the final hazard risk score.
        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }
}
