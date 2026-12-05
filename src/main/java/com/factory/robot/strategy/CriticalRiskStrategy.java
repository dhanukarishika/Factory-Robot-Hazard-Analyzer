package com.factory.robot.strategy;

/** Risk multiplier implementation for a critical machine. */
public final class CriticalRiskStrategy implements MachineryRiskStrategy {

    /** Returns the required Critical machinery multiplier. */
    @Override
    public double getRiskFactor() {
        return 3.0;
    }
}
