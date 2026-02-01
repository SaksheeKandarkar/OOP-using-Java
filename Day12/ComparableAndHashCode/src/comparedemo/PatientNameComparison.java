package comparedemo;

import java.util.Comparator;

public class PatientNameComparison implements Comparator<Patient> {

	@Override
	public int compare(Patient o1, Patient o2) {
		
		//return o1.name.compareTo(o2.name);//ascending
		return o2.name.compareTo(o1.name);//descending
	}

}
