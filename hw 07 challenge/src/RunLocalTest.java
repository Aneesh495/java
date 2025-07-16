import org.junit.Test;
import org.junit.After;
import java.lang.reflect.Field;
import org.junit.Assert;
import org.junit.Before;
import org.junit.rules.Timeout;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

import javax.swing.*;
import java.io.*;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;

import static org.junit.Assert.*;

/**
 * A framework to run public test cases.
 *
 * <p>Purdue University -- CS18000 -- Summer 2022</p>
 *
 * @author Purdue CS
 * @version June 13, 2022
 */
public class RunLocalTest {
    public static void main(String[] args) {
        Result result = JUnitCore.runClasses(TestCase.class);
        System.out.printf("Test Count: %d.\n", result.getRunCount());
        if (result.wasSuccessful()) {
            System.out.printf("Excellent - all local tests ran successfully.\n");
        } else {
            System.out.printf("Tests failed: %d.\n", result.getFailureCount());
            for (Failure failure : result.getFailures()) {
                System.out.println(failure.toString());
            }
        }
    }

    /**
     * A set of public test cases.
     *
     * <p>Purdue University -- CS18000 -- Summer 2022</p>
     *
     * @author Purdue CS
     * @version June 13, 2022
     */
    public static class TestCase {
        private final PrintStream originalOutput = System.out;
        private final InputStream originalSysin = System.in;

        @SuppressWarnings("FieldCanBeLocal")
        private ByteArrayInputStream testIn;

        @SuppressWarnings("FieldCanBeLocal")
        private ByteArrayOutputStream testOut;

        @Before
        public void outputStart() {
            testOut = new ByteArrayOutputStream();
            System.setOut(new PrintStream(testOut));
        }

        @After
        public void restoreInputAndOutput() {
            System.setIn(originalSysin);
            System.setOut(originalOutput);
        }

        private String getOutput() {
            return testOut.toString();
        }

        @SuppressWarnings("SameParameterValue")
        private void receiveInput(String str) {
            testIn = new ByteArrayInputStream(str.getBytes());
            System.setIn(testIn);
        }

        @Test(timeout = 1000)
        public void testOne() {
            // Set the input
            String input = "5" + System.lineSeparator() + "1,2,1,1,3" + System.lineSeparator() + "3,6,6,6,3" +
                    System.lineSeparator() + "5,3,1,2,4" + System.lineSeparator() + "1,1,2,4,4" + System.lineSeparator()
                    + "4,2,2,2,3" + System.lineSeparator() + "1,2,3,4,6" + System.lineSeparator() + "2,2,2,2,4"
                    + System.lineSeparator() + "5,5,1,2,1" + System.lineSeparator() + "2,3,4,4,6"
                    + System.lineSeparator() + "2,4,4,4,3" + System.lineSeparator();

            // Expected result
            String expected = "Welcome to Yahtzee!\n"
                    + "Enter the number of rolls for each player in the game\n"
                    + "Enter the roll results separated by commas for roll 1 for player 1.\n"
                    + "Enter the roll results separated by commas for roll 1 for player 2.\n"
                    + "Enter the roll results separated by commas for roll 2 for player 1.\n"
                    + "Enter the roll results separated by commas for roll 2 for player 2.\n"
                    + "Enter the roll results separated by commas for roll 3 for player 1.\n"
                    + "Enter the roll results separated by commas for roll 3 for player 2.\n"
                    + "Enter the roll results separated by commas for roll 4 for player 1.\n"
                    + "Enter the roll results separated by commas for roll 4 for player 2.\n"
                    + "Enter the roll results separated by commas for roll 5 for player 1.\n"
                    + "Enter the roll results separated by commas for roll 5 for player 2.\n"
                    + "Player 1 scored the following: Four of a Kind\n"
                    + "Player 2 scored the following: Full House\n"
                    + "Player 2 is the winner by a score of 25-12!";

            // Runs the program with the input values
            receiveInput(input);
            YahtzeeGame.main(new String[0]);

            // Retrieves the output from the program
            String output = getOutput();

            // Trims the output and verifies it is correct.
            output = output.replace("\r\n", "\n");
            assertEquals("Ensure that your results match the format of the ones given in the handout!",
                    expected.trim(), output.trim());
        }

    }
}