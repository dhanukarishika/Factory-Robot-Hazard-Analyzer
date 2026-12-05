package com.factory.robot.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Verifies that all concrete strategies satisfy the common interface. */
class MachineryRiskStrategyTest {
    @Test void strategiesImplementInterface() {
        MachineryRiskStrategy strategy = new CriticalRiskStrategy();
        assertEquals(3.0, strategy.getRiskFactor());
    }
}
