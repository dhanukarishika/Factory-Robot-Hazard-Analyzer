package com.factory.robot.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Confirms the critical machinery risk multiplier. */
class CriticalRiskStrategyTest {
    @Test void factorMatchesRequirement() {
        assertEquals(3.0, new CriticalRiskStrategy().getRiskFactor());
    }
}
