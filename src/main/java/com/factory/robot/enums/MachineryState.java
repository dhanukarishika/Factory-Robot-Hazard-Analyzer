
package com.factory.robot.enums;

/**
 * Represents the supported machinery conditions.
 *
 * UC7: Defines valid machinery states and
 * their corresponding risk factors.
 */
public enum MachineryState {

    // Machinery states with their respective risk factors.
    Worn(1.3),
    Faulty(2.0),
    Critical(3.0);

    // Risk factor associated with a machinery state.
    private final double riskFactor;

    /**
     * Creates a machinery state with its risk factor.
     *
     * @param riskFactor factor used for hazard calculation
     */
    MachineryState(double riskFactor) {
        this.riskFactor = riskFactor;
    }

    /**
     * Returns the risk factor of this state.
     *
     * @return machinery risk factor
     */
    public double getRiskFactor() {
        return riskFactor;
    }
}
