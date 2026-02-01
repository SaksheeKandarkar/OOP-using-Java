package listdemo;

public class Person {
	int id;
	String nm;
	public Person(int id, String nm) {
		super();
		this.id = id;
		this.nm = nm;
	}
	
	public Person() {
		super();
		this.id = 0;
		this.nm = "No name";
	}
	@Override
	public String toString() {
		return "Person [id=" + id + ", nm=" + nm + "]";
	}
	

}
