package basic;

public class Demo extends Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//1st way
Vehicle v=new Demo();

//2nd way
Demo d3=new Demo();
d3.run();

v.run();
v.Engine();
}
	@Override
	public void Engine() {
		// TODO Auto-generated method stub
		System.out.println("NS200");
	}

}
