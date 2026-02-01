package hashingDemo;

import java.util.Objects;

public class Emp {
	int id;
	String name;
	float salary;
	String city;
	public Emp(int id, String name, float salary,String city) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.city=city;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + ", City = "+city+ "]";
	}
	
	//Override Hashcode to create have your own logic for Grouping
	@Override
	public int hashCode() {
		if(salary>0 && salary<=1000)
			return 10;
		else if(salary>1001 && salary<=3000)
			return 20;
		else
			return 30;
		
	}
	
	//Overring Eqals for value comparison not referance equality
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return Objects.equals(city, other.city) && id == other.id && Objects.equals(name, other.name)
				&& Float.floatToIntBits(salary) == Float.floatToIntBits(other.salary);
	}
	

}
