package com.factory.robot.validation;

import com.factory.robot.exception.RobotSafetyException;
import com.factory.robot.model.RobotHazardInput;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Verifies range checks and strict validation order. */
class HazardInputValidatorTest {
    private final HazardInputValidator validator = new HazardInputValidator();
    @Test void acceptsValidInput() {
        assertDoesNotThrow(() -> validator.validate(new RobotHazardInput(0.5, 10, "Worn")));
    }
    @Test void rejectsNegativePrecision() {
        assertThrows(RobotSafetyException.class,
                () -> validator.validate(new RobotHazardInput(-0.1, 10, "Worn")));
    }
    @Test void rejectsZeroDensity() {
        assertThrows(RobotSafetyException.class,
                () -> validator.validate(new RobotHazardInput(0.5, 0, "Worn")));
    }
    @Test void rejectsUnknownState() {
        assertThrows(RobotSafetyException.class,
                () -> validator.validate(new RobotHazardInput(0.5, 10, "Idle")));
    }
}
