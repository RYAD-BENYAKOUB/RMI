package RmiServer;
import java.rmi.*;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class INTR_CalculatorIMPL extends UnicastRemoteObject implements INTR_Calculator{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public ServerGUI serverGUI;
	protected INTR_CalculatorIMPL() throws RemoteException {
		super();
		// TODO Auto-generated constructor stub
	}
	public static void main(String[] args) {
		try {
			INTR_CalculatorIMPL obj = new INTR_CalculatorIMPL();
			Registry registry = LocateRegistry.createRegistry(1099);
			registry.rebind("Calculator", obj);
			obj.serverGUI.getDisplay().append("Bound Calculator to registry.\n");
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		}
	}
	

	@Override
	public float add(String val1, String val2) throws RemoteException {
		// TODO Auto-generated method stub
		float num1 = Integer.parseInt(val1);
		float num2 = Integer.parseInt(val2);
		float total = num1 + num2;
		serverGUI.getDisplay().append("First Number: " + num1 + "\n");
		serverGUI.getDisplay().append("Second Number: " + num2 + "\n");
		serverGUI.getDisplay().append("Operator: +\n");
		serverGUI.getDisplay().append("Data to Client: " + total + "\n");
		return total;
		
	}

	@Override
	public float subtract(String val1, String val2) throws RemoteException {
		// TODO Auto-generated method stub
		float num1 = Integer.parseInt(val1);
		float num2 = Integer.parseInt(val2);
		float total = num1 - num2;
		serverGUI.getDisplay().append("First Number: " + num1 + "\n");
		serverGUI.getDisplay().append("Second Number: " + num2 + "\n");
		serverGUI.getDisplay().append("Operator: -\n");
		serverGUI.getDisplay().append("Data to Client: " + total + "\n\n");
		return total;
	}

	@Override
	public float multiply(String val1, String val2) throws RemoteException {
		// TODO Auto-generated method stub
		float num1 = Integer.parseInt(val1);
		float num2 = Integer.parseInt(val2);
		float total = num1 * num2;
		serverGUI.getDisplay().append("First Number: " + num1 + "\n");
		serverGUI.getDisplay().append("Second Number: " + num2 + "\n");
		serverGUI.getDisplay().append("Operator: *\n");
		serverGUI.getDisplay().append("Data to Client: " + total + "\n");
		return total;
	}

	@Override
	public float divide(String val1, String val2) throws RemoteException {
		// TODO Auto-generated method stub
		float num1 = Integer.parseInt(val1);
		float num2 = Integer.parseInt(val2);
		float total = num1 / num2;
		serverGUI.getDisplay().append("First Number: " + num1 + "\n");
		serverGUI.getDisplay().append("Second Number: " + num2 + "\n");
		serverGUI.getDisplay().append("Operator: /\n");
		serverGUI.getDisplay().append("Data to Client: " + total + "\n");
		return total;
	}
	
}
