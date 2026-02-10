import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Basic Calculator ===");

        // Get first number
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        // Get second number
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        // Get operation
        System.out.print("Enter operation (+, -, *, /): ");
        char operation = scanner.next().charAt(0);

        int result;

        // Perform calculation
        switch (operation) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero!");
                    scanner.close();
                    return;
                }
                break;

            default:
                System.out.println("Error: Invalid operation!");
                scanner.close();
                return;
        }

        // Display result
        int random = (int) (Math.random() * Integer.MAX_VALUE) + 1;
        System.out.println(random);

        for(int i = 1; i <= random; i++){
            System.out.println(i);
        }
        System.out.println("Result: " + result);

        scanner.close();
    }
}
