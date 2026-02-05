import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class CalculatorClient {

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        try {
            Registry registry = LocateRegistry.getRegistry(host);
            Calculator stub = (Calculator) registry.lookup("Calculator");

            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter operation (+, -, *, /): ");
            String op = scanner.next();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            double result = stub.calculate(a, b, op);
            if (Double.isNaN(result)) {
                System.out.println("Error: invalid operation or division by zero.");
            } else {
                System.out.println("Result: " + result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
