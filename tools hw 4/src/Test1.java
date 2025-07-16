import java.util.*;

enum Operation
{
    ADD, SUBTRACT, MULTIPLY, DIVIDE
}
public class Test1 {

    public static double basicCalculator(final Operation operation, final int num1, final int num2){
        double result = 0;

            if (operation.equals("ADD")) {
                // if operation = ADD, return the sum
                result = num1 + num2;
                return result;
            }
            else if (operation.equals("SUBTRACT")) {
                result = num1 - num2;
                return result;
            }
            else if (operation.equals("MULTIPLY")) {
                result = num1 * num2;
                return result;
            }
            else if (operation.equals("DIVIDE")) {
                if (num2 == 0) {
                    System.out.println("Can't divide by 0");
                } else {
                    result = ((double) num1) / num2;
                }
                return result;
            }
            else return 0;
    }

    public static void main(final String[] args) {
        System.out.println(basicCalculator(Operation.DIVIDE, 1, 2));
    }
}