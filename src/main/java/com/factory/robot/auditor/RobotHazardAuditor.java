
package com.factory.robot.auditor;

import com.factory.robot.exception.RobotSafetyException;

/**
 * Validates factory robot safety parameters
 * and calculates the hazard risk score.
 *
 * UC6: Uses a custom checked exception
 * to handle invalid input values.
 */
public class RobotHazardAuditor {

    /**
     * Validates inputs and calculates the hazard risk score.
     *
     * @param armPrecision precision of the robot arm
     * @param workerDensity number of workers in the area
     * @param machineryState current condition of machinery
     * @return calculated robot hazard risk score
     * @throws RobotSafetyException if any input is invalid
     */
    public double calculateHazardRisk(
            double armPrecision,
            int workerDensity,
            String machineryState) throws RobotSafetyException {

        // Validate arm precision between 0.0 and 1.0.
        if (!Double.isFinite(armPrecision)
                || armPrecision < 0.0
                || armPrecision > 1.0) {

            throw new RobotSafetyException(
                    "Error: Arm precision must be 0.0-1.0");
        }

        // Validate worker density between 1 and 20.
        if (workerDensity < 1 || workerDensity > 20) {

            throw new RobotSafetyException(
                    "Error: Worker density must be 1-20");
        }

        // Validate machinery state using case-sensitive comparison.
        if (!"Worn".equals(machineryState)
                && !"Faulty".equals(machineryState)
                && !"Critical".equals(machineryState)) {

            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }

        // Determine the appropriate machinery risk factor.
        double machineRiskFactor;

        if (machineryState.equals("Worn")) {

            machineRiskFactor = 1.3;

        } else if (machineryState.equals("Faulty")) {

            machineRiskFactor = 2.0;

        } else {

            machineRiskFactor = 3.0;
        }

        // Calculate and return the total hazard risk score.
        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }
}
