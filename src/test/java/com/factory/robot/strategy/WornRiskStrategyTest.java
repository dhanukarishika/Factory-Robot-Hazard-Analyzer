package com.factory.robot.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Confirms the worn machinery risk multiplier. */
class WornRiskStrategyTest {
    @Test void factorMatchesRequirement() {
        assertEquals(1.3, new WornRiskStrategy().getRiskFactor());
    }
}
