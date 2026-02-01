package comparedemo;

public class Patient implements Comparable<Patient> {
	String name;
	int emergencyLevel;
	
		
	public Patient(String name, int emergencyLevel) {
		super();
		this.name = name;
		this.emergencyLevel = emergencyLevel;
	}


	@Override
	public String toString() {
		return "Patient [name=" + name + ", emergencyLevel=" + emergencyLevel + "]";
	}


	@Override
	public int compareTo(Patient p) {
		
		//return p.emergencyLevel -this.emergencyLevel; //descending
		return this.emergencyLevel -p.emergencyLevel; //descending
	}
	
}
