package com.factory.robot.strategy;

/** Risk multiplier implementation for a worn machine. */
public final class WornRiskStrategy implements MachineryRiskStrategy {

    /** Returns the required Worn machinery multiplier. */
    @Override
    public double getRiskFactor() {
        return 1.3;
    }
}
