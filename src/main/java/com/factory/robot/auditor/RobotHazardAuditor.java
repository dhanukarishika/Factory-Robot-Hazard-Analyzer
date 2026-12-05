
package com.factory.robot.auditor;

import com.factory.robot.exception.RobotSafetyException;
import com.factory.robot.factory.MachineryRiskFactory;

/**
 * Validates robot safety parameters and calculates
 * the hazard risk score.
 *
 * UC7: Uses MachineryRiskFactory for risk factor mapping.
 */
public class RobotHazardAuditor {

    // Factory responsible for machinery risk mapping.
    private final MachineryRiskFactory machineryRiskFactory =
            new MachineryRiskFactory();

    /**
     * Validates inputs and calculates the hazard risk score.
     *
     * @param armPrecision robot arm precision from 0.0 to 1.0
     * @param workerDensity number of nearby workers from 1 to 20
     * @param machineryState machinery condition
     * @return calculated hazard risk score
     * @throws RobotSafetyException if any input is invalid
     */
    public double calculateHazardRisk(
            double armPrecision,
            int workerDensity,
            String machineryState) throws RobotSafetyException {

        // Validate arm precision.
        if (!Double.isFinite(armPrecision)
                || armPrecision < 0.0
                || armPrecision > 1.0) {

            throw new RobotSafetyException(
                    "Error: Arm precision must be 0.0-1.0");
        }

        // Validate worker density.
        if (workerDensity < 1 || workerDensity > 20) {

            throw new RobotSafetyException(
                    "Error: Worker density must be 1-20");
        }

        // Delegate machinery state mapping to the factory.
        // Invalid states trigger RobotSafetyException.
        double machineRiskFactor =
                machineryRiskFactory.getRiskFactor(machineryState);

        // Calculate the risk caused by reduced arm precision.
        double precisionRisk = (1.0 - armPrecision) * 15.0;

        // Calculate the risk caused by worker density.
        double workerRisk = workerDensity * machineRiskFactor;

        // Return the total hazard risk score.
        return precisionRisk + workerRisk;
    }
}
