package RmiServer;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface INTR_Calculator extends Remote {
	float add(String val1, String val2) throws RemoteException;
    float subtract(String val1, String val2) throws RemoteException;
    float multiply(String val1, String val2) throws RemoteException;
    float divide(String val1, String val2) throws RemoteException;

}
