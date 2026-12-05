package com.factory.robot.factory;

import com.factory.robot.exception.RobotSafetyException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Confirms that the factory selects correct risk strategies. */
class MachineryRiskFactoryTest {
    private final MachineryRiskFactory factory = new MachineryRiskFactory();
    @Test void selectsStrategies() throws Exception {
        assertEquals(1.3, factory.create("Worn").getRiskFactor());
        assertEquals(2.0, factory.create("Faulty").getRiskFactor());
        assertEquals(3.0, factory.create("Critical").getRiskFactor());
    }
    @Test void rejectsUnknownState() {
        assertThrows(RobotSafetyException.class, () -> factory.create("Optimal"));
    }
}
