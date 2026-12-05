package com.factory.robot.auditor;

import com.factory.robot.exception.RobotSafetyException;
import com.factory.robot.factory.MachineryRiskFactory;
import com.factory.robot.model.RobotHazardInput;
import com.factory.robot.strategy.MachineryRiskStrategy;
import com.factory.robot.validation.HazardInputValidator;

/**
 * Performs hazard calculations while keeping input validation and risk
 * mapping in dedicated, reusable components.
 */
public final class RobotHazardAuditor {
    private static final double PRECISION_MULTIPLIER = 15.0;
    private final HazardInputValidator validator;
    private final MachineryRiskFactory riskFactory;

    /** Creates the auditor with its standard validator and risk factory. */
    public RobotHazardAuditor() {
        this(new HazardInputValidator(), new MachineryRiskFactory());
    }

    /** Allows dependencies to be supplied for testing or future extension. */
    public RobotHazardAuditor(HazardInputValidator validator, MachineryRiskFactory riskFactory) {
        this.validator = java.util.Objects.requireNonNull(validator);
        this.riskFactory = java.util.Objects.requireNonNull(riskFactory);
    }

    /**
     * Computes ((1 - armPrecision) * 15) + (workerDensity * riskFactor).
     * The capitalized method name follows the provided assignment signature.
     *
     * @param armPrecision value between 0.0 and 1.0 inclusive
     * @param workerDensity value between 1 and 20 inclusive
     * @param machineryState exactly Worn, Faulty, or Critical
     * @return the hazard risk score
     * @throws RobotSafetyException when an input violates the requirements
     */
    public double CalculateHazardRisk(double armPrecision, int workerDensity,
                                      String machineryState) throws RobotSafetyException {
        RobotHazardInput input = new RobotHazardInput(armPrecision, workerDensity, machineryState);

        // Validate all inputs before obtaining a machinery multiplier.
        validator.validate(input);
        MachineryRiskStrategy strategy = riskFactory.create(input.getMachineryState());

        double precisionRisk = (1.0 - input.getArmPrecision()) * PRECISION_MULTIPLIER;
        double exposureRisk = input.getWorkerDensity() * strategy.getRiskFactor();
        return precisionRisk + exposureRisk;
    }

    /** Conventional Java-style alias; the required method remains available. */
    public double calculateHazardRisk(double armPrecision, int workerDensity,
                                      String machineryState) throws RobotSafetyException {
        return CalculateHazardRisk(armPrecision, workerDensity, machineryState);
    }
}
