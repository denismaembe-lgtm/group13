import java.util.scanner;

public static double calculation(double a, double b, String operator) {
    double result = 0;
    switch (operator) {
        case "+":
            result = a + b;
            break;
        case "-":
            result = a - b;
            break;
        case "*":
            result = a * b;
            break;
        case "/":
            if (b != 0) {
                result = a / b;
            } else {
                System.out.println("Error: Division by zero");
            }
            break;
        default:
            System.out.println("Error: Invalid operator");
    }
    // Static method to perffom calculation {
}

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter first number: ");
    double num1 = scanner.nextDouble();
    System.out.print("Enter second number: ");
    double num2 = scanner.nextDouble();
    System.out.print("Enter operator (+, -, *, /): ");
    String operator = scanner.next();
    double result = calculation(num1, num2, operator);
    System.out.println("Result: " + result);
    scanner.close();
}
