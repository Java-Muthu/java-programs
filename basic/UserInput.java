package basic;
import java.util.Scanner;
public class UserInput {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);	//scanner obj
		
		System.out.println("enter name: ");
		String name=sc.nextLine();
		
		System.out.println("enter email: ");
		String email=sc.nextLine();
		
		System.out.println("enter address: ");
		String address=sc.nextLine();
		
		System.out.println("enter reg: ");
		int reg=sc.nextInt();
		
		System.out.println("enter mark:");
		int mark=sc.nextInt();
		
		System.out.println("enter avg:");
		float avg=sc.nextFloat();
		
		System.out.println("enter grade :");
		char grade=sc.next().charAt(0);
		
		System.out.println("---My Details---");
		System.out.println("Reg\t:"+reg);
		System.out.println("Name\t:"+name);
		System.out.println("Email\t:"+email);
		System.out.println("Address\t:"+address);
		System.out.println("Mark\t:"+mark);
		System.out.println("Average\t:"+avg);
		System.out.println("Grade\t:"+grade);
		
		
		
		
//		System.out.println("enter a value :");
//		int a=sc.nextInt();
//		
//		System.out.println("enter b value :");
//		int b=sc.nextInt();
//		
//		Functions f3=new Functions();
//		f3.add(a, b)//void
//		//System.out.println(f3.add(a, b));
//		
//		
//		int total=f3.add(a, b);
//		System.out.println(total);
		
		
	}

}
