
package com.factory.robot.factory;

import com.factory.robot.enums.MachineryState;
import com.factory.robot.exception.RobotSafetyException;

/**
 * Converts machinery state input into its risk factor.
 *
 * UC7: Separates machinery risk mapping from
 * the main hazard calculation logic.
 */
public class MachineryRiskFactory {

    /**
     * Retrieves the risk factor for a machinery state.
     *
     * @param machineryState machinery condition entered by user
     * @return risk factor for the provided condition
     * @throws RobotSafetyException if state is unsupported
     */
    public double getRiskFactor(String machineryState)
            throws RobotSafetyException {

        // Reject null or unsupported machinery states.
        if (machineryState == null) {
            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }

        try {

            // Convert the exact input string into an enum constant.
            // Enum matching is case-sensitive.
            MachineryState state =
                    MachineryState.valueOf(machineryState);

            // Return the risk factor defined for the state.
            return state.getRiskFactor();

        } catch (IllegalArgumentException exception) {

            // Convert invalid enum values into a safety exception.
            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }
    }
}
