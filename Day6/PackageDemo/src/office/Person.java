package office;

import utility.Date;

public class Person {
	private int id;
	private String name;
	private Date dob;
	
	public Person(int id, String name, int dd, int mm,int yy) {
		super();
		this.id = id;
		this.name = name;
		this.dob = new Date(dd,mm,yy);
	}
	
	public Person() {
		
		this.id = 0;
		this.name = "Default";
		this.dob = new Date();
	}
	
	public void display()
	 {
		 System.out.println("Person Class");
		 dob.showDate();
	 }

}
