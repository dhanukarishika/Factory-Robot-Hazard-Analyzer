package com.factory.robot.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Confirms the immutable model stores all inputs accurately. */
class RobotHazardInputTest {
    @Test void exposesConstructorValues() {
        RobotHazardInput input = new RobotHazardInput(0.4, 7, "Faulty");
        assertEquals(0.4, input.getArmPrecision());
        assertEquals(7, input.getWorkerDensity());
        assertEquals("Faulty", input.getMachineryState());
    }
}
