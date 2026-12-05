package com.factory.robot.auditor;

import com.factory.robot.exception.RobotSafetyException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Tests the required formula and input-error behavior. */
class RobotHazardAuditorTest {
    private final RobotHazardAuditor auditor = new RobotHazardAuditor();

    @Test void sampleOne() throws Exception {
        assertEquals(37.5, auditor.CalculateHazardRisk(0.5, 10, "Critical"), 1e-9);
    }
    @Test void invalidPrecision() {
        RobotSafetyException error = assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(1.3, 4, "Worn"));
        assertEquals("Error: Arm precision must be 0.0-1.0", error.getMessage());
    }
    @Test void invalidDensity() {
        RobotSafetyException error = assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(0.7, 26, "Critical"));
        assertEquals("Error: Worker density must be 1-20", error.getMessage());
    }
    @Test void unsupportedState() {
        RobotSafetyException error = assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(0.3, 14, "Optimal"));
        assertEquals("Error: Unsupported machinery state", error.getMessage());
    }
    @Test void bothPrecisionBoundaries() throws Exception {
        assertEquals(1.3, auditor.CalculateHazardRisk(1.0, 1, "Worn"), 1e-9);
        assertEquals(75.0, auditor.CalculateHazardRisk(0.0, 20, "Critical"), 1e-9);
    }
    @Test void finitePrecisionRequired() {
        assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(Double.NaN, 10, "Worn"));
    }
    @Test void lowercaseStateRejected() {
        assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(0.5, 10, "critical"));
    }
    @Test void precisionErrorPrecedesOtherErrors() {
        RobotSafetyException error = assertThrows(RobotSafetyException.class,
                () -> auditor.CalculateHazardRisk(2.0, 0, "Invalid"));
        assertEquals("Error: Arm precision must be 0.0-1.0", error.getMessage());
    }
}
