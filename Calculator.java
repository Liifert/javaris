import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    double calculate(double a, double b, String operation) throws RemoteException;
}
