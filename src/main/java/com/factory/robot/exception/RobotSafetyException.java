package com.factory.robot.exception;

/**
 * A checked exception that carries an exact safety-validation error message.
 * The caller can display the message through {@link #getMessage()}.
 */
public class RobotSafetyException extends Exception {

    /** Creates an exception containing the message for the user. */
    public RobotSafetyException(String message) {
        super(message);
    }
}
