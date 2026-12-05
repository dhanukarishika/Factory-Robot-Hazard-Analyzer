package com.factory.robot.model;

/** Immutable holder for the three inputs used in a hazard assessment. */
public final class RobotHazardInput {
    private final double armPrecision;
    private final int workerDensity;
    private final String machineryState;

    /** Stores inputs; validation is deliberately delegated to the validator. */
    public RobotHazardInput(double armPrecision, int workerDensity, String machineryState) {
        this.armPrecision = armPrecision;
        this.workerDensity = workerDensity;
        this.machineryState = machineryState;
    }

    /** Returns precision of the robot arm. */
    public double getArmPrecision() { return armPrecision; }

    /** Returns number of workers exposed to the robot. */
    public int getWorkerDensity() { return workerDensity; }

    /** Returns the original case-sensitive state string. */
    public String getMachineryState() { return machineryState; }
}
