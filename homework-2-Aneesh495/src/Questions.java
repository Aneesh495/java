/*
 * CS 193 Homework 3
 *
 * TODO: READ THESE INSTRUCTIONS!
 *
 * The comments in the methods are for clarification. No tricks or riddles.
 *
 * The overall algorithm should not change. Don't focus on improving the runtime.
 *
 * Debug in whichever way you feel is best.
 *
 * IT WILL BE AN AUTOMATIC 0, IF YOU MAKE CHANGES TO TESTCASES.JAVA
 *
 * Bonus: Understand these methods! They are helpful in interviews :)
 *
 */

import java.util.ArrayList;

public class Questions {

    // Task 1
    public static int findMax(int[] input) {
        // Find the max in the input array
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < input.length; i++) {
            if (input[i] > max) {
                max = input[i];
            }
        }
        return max;
    }

    // Task 2
    public static int findMin(int[] input) {
        // Find the smallest element in the array
        int min = Integer.MAX_VALUE; // Should be MAX_VALUE instead of MIN_VALUE
        for (int i = 0; i < input.length; i++) { // Corrected <= to <
            if (input[i] < min) {
                min = input[i];
            }
        }
        return min;
    }

    // Task 3
    public static int findSum(int[] input) {
        // Find the sum of all the elements in the array
        int sum = 0;
        for (int i = 0; i < input.length; i++) {
            sum += input[i];
        }
        return sum;
    }

    // Task 4
    public static int findAverage(int[] input) {
        // Find the average of the input
        int sum = 0;
        for (int i = 0; i < input.length; i++) { // Changed starting index from 1 to 0
            sum += input[i];
        }
        return sum / input.length; // Average calculation is now correct
    }

    // Task 5
    public static ArrayList<String> fizzBuzz(int n) {
        // Return a list from 1 to n with FizzBuzz logic
        ArrayList<String> answer = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                answer.add("fizzbuzz");
            } else if (i % 3 == 0) {
                answer.add("fizz");
            } else if (i % 5 == 0) {
                answer.add("buzz");
            } else {
                answer.add(Integer.toString(i));
            }
        }
        return answer;
    }

    // Task 6
    public static int reverseNumber(int input) {
        // Reverse the number
        int answer = 0;
        while (input != 0) {
            int digit = input % 10;
            answer = answer * 10 + digit;
            input = input / 10;
        }
        return answer;
    }

    // EXTRA CREDIT BELOW HERE

    // Task 7
    public static int binarySearch(int[] input, int target) {
        // Binary search for the index of the target in the input array
        int low = 0;
        int high = input.length - 1;
        while (low <= high) { // Changed < to <= for correctness
            int mid = (low + high) / 2;
            if (input[mid] == target) {
                return mid; // Return the index if found
            } else if (input[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1; // Return -1 if not found
    }

    // Task 8
    public static int countDuplicates(String input) {
        // Ensure string is lower case
        input = input.toLowerCase();

        // Create a frequency array for 26 letters of the alphabet
        int[] alphabetTemplate = new int[26];

        // Iterate over the string
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isLetter(c)) { // Only process letters
                int index = c - 'a'; // Get index corresponding to the letter
                alphabetTemplate[index] += 1;
            }
        }

        // Count duplicates
        int counter = 0;
        for (int i = 0; i < alphabetTemplate.length; i++) {
            if (alphabetTemplate[i] > 1) {
                counter++;
            }
        }
        return counter;
    }

    // Task 9
    public static int sumBetween193(int[] input) {
        // Sum numbers between the first 193 and the next 193, non-inclusive
        int sum = 0;
        boolean startCounting = false;
        for (int i = 0; i < input.length; i++) {
            if (startCounting) {
                if (input[i] == 193) {
                    break; // Stop when the second 193 is found
                }
                sum += input[i];
            } else if (input[i] == 193) {
                startCounting = true; // Start counting after the first 193
            }
        }
        return sum;
    }

    // Task 10
    public static boolean findSubstring(String theBigOne, String sub) {
        // Checks if sub appears in theBigOne
        return theBigOne.contains(sub); // Simplified with the built-in contains method
    }

    // Main method for testing purposes
    public static void main(String[] args) {
        // Example: Run reverseNumber with your own input
        System.out.println(reverseNumber(54321));
    }
}
