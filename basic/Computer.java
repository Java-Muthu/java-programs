package basic;

public class Computer {
	
	String name;
	String Ram;//attributes,field,data member
	int Price=10000;
	float f=8.9f;
	String Os;

	public void display() {   //methods
		System.out.println("Watching Movies");
		System.out.println("Playing Game");
	}
	public void Learning() {
		System.out.println("Learning Java");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computer lenova = new Computer();
		System.out.println(lenova.name);
		lenova.name="lenova";
		System.out.println(lenova.name);
		lenova.display();
		
	}

}
