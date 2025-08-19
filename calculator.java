import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("Choose operation:");
        System.out.println("1 = Addition");
        System.out.println("2 = Subtraction");
        System.out.println("3 = Multiplication");
        System.out.println("4 = Division");
        int choice = input.nextInt();

        double result = 0;

        if (choice == 1) { // Addition
            result = num1 + num2;
            System.out.println("Result: " + result);
        } else if (choice == 2) { // Subtraction
            result = num1 - num2;
            System.out.println("Result: " + result);
        } else if (choice == 3) { // Multiplication
            result = num1 * num2;
            System.out.println("Result: " + result);
        } else if (choice == 4) { // Division
            if (num2 != 0) {
                result = num1 / num2;
                System.out.println("Result: " + result);
            } else {
                System.out.println("Cannot divide by zero!");
            }
        } else {
            System.out.println("Invalid Choice!");
        }
    }
}import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("Choose operation:");
        System.out.println("1 = Addition");
        System.out.println("2 = Subtraction");
        System.out.println("3 = Multiplication");
        System.out.println("4 = Division");
        int choice = input.nextInt();

        double result = 0;

        if (choice == 1) { // Addition
            result = num1 + num2;
            System.out.println("Result: " + result);
        } else if (choice == 2) { // Subtraction
            result = num1 - num2;
            System.out.println("Result: " + result);
        } else if (choice == 3) { // Multiplication
            result = num1 * num2;
            System.out.println("Result: " + result);
        } else if (choice == 4) { // Division
            if (num2 != 0) {
                result = num1 / num2;
                System.out.println("Result: " + result);
            } else {
                System.out.println("Cannot divide by zero!");
            }
        } else {
            System.out.println("Invalid Choice!");
        }
    }
}