import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CalculatorServer implements Calculator {

    public CalculatorServer() {
    }

    @Override
    public double calculate(double a, double b, String operation) throws RemoteException {
        if (operation == null) {
            System.err.println("Operation is null");
            return Double.NaN;
        }

        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    System.err.println("Division by zero");
                    return Double.NaN;
                }
                return a / b;
            default:
                System.err.println("Unknown operation: " + operation);
                return Double.NaN;
        }
    }

    public static void main(String[] args) {
        try {
            // Явно указываем, что RMI должен использовать localhost,
            // чтобы избежать проблем с адресом вида 172.x.x.x
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");

            CalculatorServer obj = new CalculatorServer();
            Calculator stub = (Calculator) UnicastRemoteObject.exportObject(obj, 0);

            // Создаём локальный RMI‑реестр на порту 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("Calculator", stub);

            System.out.println("Server ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
