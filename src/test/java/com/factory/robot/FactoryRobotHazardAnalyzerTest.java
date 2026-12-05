package com.factory.robot;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

/** Exercises the console program using input streams rather than manual typing. */
class FactoryRobotHazardAnalyzerTest {
    /** Runs the entry point with sample input and captures printed text. */
    private String runProgram(String data) {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            FactoryRobotHazardAnalyzer.main(new String[0]);
            return output.toString(StandardCharsets.UTF_8);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
    }
    @Test void printsValidScore() {
        assertTrue(runProgram("0.5\n10\nCritical\n")
                .contains("Robot Hazard Risk Score: 37.5"));
    }
    @Test void printsInvalidStateMessage() {
        assertTrue(runProgram("0.3\n14\nOptimal\n")
                .contains("Error: Unsupported machinery state"));
    }
    @Test void handlesNonNumericInput() {
        assertTrue(runProgram("abc\n")
                .contains("Error: Invalid numeric input"));
    }
}
