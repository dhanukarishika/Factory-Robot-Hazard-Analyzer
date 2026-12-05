package com.factory.robot.validation;

import com.factory.robot.enums.MachineryState;
import com.factory.robot.exception.RobotSafetyException;
import com.factory.robot.model.RobotHazardInput;

/** Checks all inputs in the required order before calculating any risk. */
public final class HazardInputValidator {

    /**
     * Validates precision, density and state in that order.
     * The first invalid value determines the exception message.
     */
    public void validate(RobotHazardInput input) throws RobotSafetyException {
        if (input == null) {
            throw new IllegalArgumentException("Hazard input must not be null");
        }

        double precision = input.getArmPrecision();
        // NaN and infinity cannot represent an actual arm precision.
        if (!Double.isFinite(precision) || precision < 0.0 || precision > 1.0) {
            throw new RobotSafetyException("Error: Arm precision must be 0.0-1.0");
        }

        int density = input.getWorkerDensity();
        if (density < 1 || density > 20) {
            throw new RobotSafetyException("Error: Worker density must be 1-20");
        }

        // This conversion enforces exact names, including capitalization.
        MachineryState.fromInput(input.getMachineryState());
    }
}
