import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class CalculatorClient {

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        try {
            Registry registry = LocateRegistry.getRegistry(host);
            Calculator stub = (Calculator) registry.lookup("Calculator");

            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Enter first number: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Input error: first value must be a number.");
                    return;
                }
                double a = scanner.nextDouble();

                System.out.print("Enter operation (+, -, *, /): ");
                String op = scanner.next();
                if (!op.matches("[+\\-*/]")) {
                    System.out.println("Input error: unknown operation '" + op + "'.");
                    return;
                }

                System.out.print("Enter second number: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Input error: second value must be a number.");
                    return;
                }
                double b = scanner.nextDouble();

                double result = stub.calculate(a, b, op);
                if (Double.isNaN(result)) {
                    System.out.println("Error: invalid operation or division by zero.");
                } else {
                    System.out.println("Result: " + result);
                }
            }

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
