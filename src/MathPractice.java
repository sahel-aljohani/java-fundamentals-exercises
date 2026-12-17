import java.util.*;

/**
 * Applies the chosen operation to two random numbers (0-10).
 * Enter any number outside 1-5 to stop.
 */
public class MathPractice {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        Random R = new Random();
        int opChoice= 1;

        System.out.println("Please enter 1 for Addition,");
        System.out.println("2 for Subtraction,");
        System.out.println("3 for Multiplication,");
        System.out.println("4 for Division,");
        System.out.println("or 5 for Exponent Value");
        System.out.print("Your Option:  ");

        while (opChoice >= 1 || opChoice <= 5) {
            opChoice = S.nextInt();

            if (opChoice < 1 || opChoice > 5) {
                System.out.println("End of program!");
                break;
            }

            // Two random numbers from 0 to 10
            double num1 = R.nextInt(11);
            double num2 = R.nextInt(11);
            double result = 0;

            switch (opChoice) {
                case 1:
                    result = add(num1, num2);
                    System.out.printf("Addition: %.0f + %.0f = %.0f%n", num1, num2, result);
                    break;
                case 2:
                    result = subtract(num1, num2);
                    System.out.printf("Subtraction: %.0f - %.0f = %.0f%n", Math.max(num1, num2), Math.min(num1, num2), result);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    System.out.printf("Multiplication: %.0f * %.0f = %.0f%n", num1, num2, result);
                    break;
                case 4:
                    result = divide(num1, num2);
                    System.out.printf("Division: %.0f / %.0f = %.2f%n", Math.max(num1, num2), Math.min(num1, num2), result);
                    break;
                case 5:
                    result = power(num1, num2);
                    System.out.printf("Exponent: %.0f ^ %.0f = %.0f%n", num1, num2, result);
                    break;
            }
            System.out.println();
            System.out.print("Your next option of operation:  ");
        }

        S.close();
    }

    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    // Subtract and divide swap the numbers so the larger one comes first
    public static double subtract(double num1, double num2) {
        if (num1 < num2) {
            double temp = num1;
            num1 = num2;
            num2 = temp;
        }
        return num1 - num2;
    }

    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public static double divide(double num1, double num2) {
        if (num1 < num2) {
            double temp = num1;
            num1 = num2;
            num2 = temp;
        }
        return num1 / num2;
    }

    public static double power(double num1, double num2) {
        return Math.pow(num1, num2);
    }
}
