package comparedemo;

public class Emp implements Comparable<Emp> {
	int id;
	String name;
	float salary;
	public Emp(int id, String name, float salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	@Override
	public int compareTo(Emp o) {
		return this.id - o.id;
		
	}
	

	
	
}
