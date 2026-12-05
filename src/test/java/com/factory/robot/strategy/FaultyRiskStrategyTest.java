package com.factory.robot.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Confirms the faulty machinery risk multiplier. */
class FaultyRiskStrategyTest {
    @Test void factorMatchesRequirement() {
        assertEquals(2.0, new FaultyRiskStrategy().getRiskFactor());
    }
}
