package comparedemo;

import java.util.Comparator;

public class EmpSalaryComparator implements Comparator<Emp> {

	@Override
	public int compare(Emp o1, Emp o2) {
		if(o1.salary >o2.salary)
			return 1;
		if(o1.salary <o2.salary)
			return -1;
		return 0;
	}

}
