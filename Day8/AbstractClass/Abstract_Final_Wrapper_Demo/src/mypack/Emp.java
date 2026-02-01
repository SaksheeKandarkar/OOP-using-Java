package mypack;

public class Emp extends Person {
	
	/*
	public  String display() {
		return "Person Details[ID=" + ID + ", name=" + name + "]";
	}*/
	
	@Override
	public String toString() {
		return "Person [ID=" + ID + ", name=" + name + "]";
	}

}
