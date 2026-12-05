package com.factory.robot.enums;

import com.factory.robot.exception.RobotSafetyException;

/** Supported machine states and their specified hazard multipliers. */
public enum MachineryState {
    WORN("Worn", 1.3),
    FAULTY("Faulty", 2.0),
    CRITICAL("Critical", 3.0);

    private final String label;
    private final double riskFactor;

    MachineryState(String label, double riskFactor) {
        this.label = label;
        this.riskFactor = riskFactor;
    }

    /** Returns the exact, case-sensitive user-facing label. */
    public String getLabel() {
        return label;
    }

    /** Returns the multiplier assigned to this machinery state. */
    public double getRiskFactor() {
        return riskFactor;
    }

    /**
     * Converts the supplied text into a state without changing its case.
     * Unsupported or null text produces the required custom exception.
     */
    public static MachineryState fromInput(String input) throws RobotSafetyException {
        for (MachineryState state : values()) {
            if (state.label.equals(input)) {
                return state;
            }
        }
        throw new RobotSafetyException("Error: Unsupported machinery state");
    }
}
