package basic;

public abstract class Vehicle {

	public void run() {   //Normal method
		System.out.println("Vehicle is running");
	}
	
	abstract public void Engine(); //Only Declaration
	
	public static void main(String []args) {
		//Vehicle v=new Vehicle();
		//v.run();
	}
}
