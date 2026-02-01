package mypack;

public  class Person {
	final int ID;
	String name;
	static int cnt=0;
	
	public Person( )
	{
		ID=++cnt;
		name="";
		
	}
	
	public Person(String nm )
	{
		ID=++cnt;
		name=nm;
		
	}
	

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public static int getCnt() {
		return cnt;
	}


	public static void setCnt(int cnt) {
		Person.cnt = cnt;
	}


	public int getID() {
		return ID;
	}

	public final String display() {
		return "Person Details[ID=" + ID + ", name=" + name + "]";
	}
	
	@Override
	public String toString() {
		return "Person [ID=" + ID + ", name=" + name + "]";
	}
	
	
	
	

}
