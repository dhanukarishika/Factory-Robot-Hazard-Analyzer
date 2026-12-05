package com.factory.robot.factory;

import com.factory.robot.enums.MachineryState;
import com.factory.robot.exception.RobotSafetyException;
import com.factory.robot.strategy.CriticalRiskStrategy;
import com.factory.robot.strategy.FaultyRiskStrategy;
import com.factory.robot.strategy.MachineryRiskStrategy;
import com.factory.robot.strategy.WornRiskStrategy;

/** Chooses the appropriate risk strategy for a supported machine state. */
public final class MachineryRiskFactory {

    /** Returns a strategy or throws the required unsupported-state error. */
    public MachineryRiskStrategy create(String machineryState) throws RobotSafetyException {
        MachineryState state = MachineryState.fromInput(machineryState);
        switch (state) {
            case WORN:
                return new WornRiskStrategy();
            case FAULTY:
                return new FaultyRiskStrategy();
            case CRITICAL:
                return new CriticalRiskStrategy();
            default:
                // Defensive branch for a hypothetical future enum value.
                throw new RobotSafetyException("Error: Unsupported machinery state");
        }
    }
}
