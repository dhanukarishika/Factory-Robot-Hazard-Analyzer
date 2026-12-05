package com.factory.robot.enums;

import com.factory.robot.exception.RobotSafetyException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Verifies strict conversion of state names and their factors. */
class MachineryStateTest {
    @Test void parsesExactLabels() throws Exception {
        assertEquals(MachineryState.WORN, MachineryState.fromInput("Worn"));
        assertEquals(MachineryState.FAULTY, MachineryState.fromInput("Faulty"));
        assertEquals(MachineryState.CRITICAL, MachineryState.fromInput("Critical"));
    }
    @Test void rejectsUnexpectedCaseAndNull() {
        assertThrows(RobotSafetyException.class, () -> MachineryState.fromInput("worn"));
        assertThrows(RobotSafetyException.class, () -> MachineryState.fromInput(null));
    }
    @Test void providesExpectedFactors() {
        assertEquals(1.3, MachineryState.WORN.getRiskFactor());
        assertEquals(2.0, MachineryState.FAULTY.getRiskFactor());
        assertEquals(3.0, MachineryState.CRITICAL.getRiskFactor());
    }
}
