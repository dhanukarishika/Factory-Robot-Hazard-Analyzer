
package com.factory.robot.exception;

/**
 * Custom checked exception for invalid robot safety inputs.
 *
 * UC6: Demonstrates exception inheritance and
 * exception-based input validation.
 *
 * The exception stores a descriptive error message
 * that can be retrieved using getMessage().
 */
public class RobotSafetyException extends Exception {

    /**
     * Constructs a RobotSafetyException with
     * the specified validation error message.
     *
     * @param message description of the validation error
     */
    public RobotSafetyException(String message) {

        // Pass the error message to the parent Exception class.
        super(message);
    }
}
