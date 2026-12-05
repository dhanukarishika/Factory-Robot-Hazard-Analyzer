package com.factory.robot.strategy;

/** Risk multiplier implementation for a faulty machine. */
public final class FaultyRiskStrategy implements MachineryRiskStrategy {

    /** Returns the required Faulty machinery multiplier. */
    @Override
    public double getRiskFactor() {
        return 2.0;
    }
}
