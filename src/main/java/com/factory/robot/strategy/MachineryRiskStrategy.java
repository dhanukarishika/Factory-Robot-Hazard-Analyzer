package com.factory.robot.strategy;

/** Interface for obtaining the multiplier of a particular machine state. */
public interface MachineryRiskStrategy {

    /** Returns the constant risk multiplier for the strategy's state. */
    double getRiskFactor();
}
