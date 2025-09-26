package basic;

public class Area {
//	public void dislay() {
//		System.out.println("printing");
//	}
	Area(){									//Constructor  Default
		System.out.println("This Is Constructor");
	}
	Area(int a){//Parameterized 
		System.out.println("Area of Square");
		int area=a*a;
		System.out.println(area);
		System.out.println("-----");
	}
	Area(int l ,int b){
	System.out.println("Area Of Rectangle");	
	int area=l*b;
	System.out.println(area);
	System.out.println("-----");
	}
	Area(double pi,int r){
		double area=pi*r*r;
		System.out.println(area);
		System.out.println("-----");
	}
public static void main(String[] args) {
		
Area a=new Area();//Implicity Calling
Area c=new Area(3.14,5);
Area r=new Area(7,5);
Area r1=new Area(10,2);
Area s=new Area(4);
a.dislay();//explicity calling
	}
}
