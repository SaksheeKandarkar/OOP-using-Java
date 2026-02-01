package Staff;

import java.io.Serializable;

public class Emp implements Serializable {
	int empid;
	String name;
	//transient float Salary;
	float Salary;
	
	public Emp(int empid, String name, float salary) {
		this.empid = empid;
		this.name = name;
		Salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [empid=" + empid + ", name=" + name + ", Salary=" + Salary + "]";
	}
	
  
}
