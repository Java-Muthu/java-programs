package basic;

public class Encapsulation {

	private String name;
	private int Reg;
	private String course;

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getReg() {
		return Reg;
	}

	public void setReg(int reg) {
		Reg = reg;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public static void main(String[] args) {
		Encapsulation stu1=new Encapsulation();
		stu1.setName("kumar");
		stu1.setReg(100);
		stu1.setCourse("IT");
		
		System.out.println(stu1.getName()+"\n"+stu1.getReg()+"\n"+stu1.getCourse());

		Encapsulation stu2=new Encapsulation();
		stu2.setName("Sri");
		stu2.setReg(101);
		stu2.setCourse("ITES");
		
		System.out.println(stu2.getName()+"\n"+stu2.getReg()+"\n"+stu2.getCourse());
		
		
		Functions f2=new Functions();
		f2.add(100,120);
	}

}
