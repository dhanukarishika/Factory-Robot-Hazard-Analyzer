package com.factory.robot.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Verifies that the custom exception retains the supplied message. */
class RobotSafetyExceptionTest {
    @Test void messageComesFromException() {
        assertEquals("custom message", new RobotSafetyException("custom message").getMessage());
    }
}
