package comparedemo;

import java.util.*;

public class PatientQueDemo {
public static void main(String[] args) {
	
	//PriorityQueue<Patient> pq = new PriorityQueue<Patient>();
	
	PriorityQueue<Patient> pq = new PriorityQueue<Patient>(new PatientNameComparison());
	pq.add(new Patient("Aditi", 5));
	pq.add(new Patient("Rahul", 2));
	pq.add(new Patient("Vinod", 3));
	pq.add(new Patient("Vishakha", 3));
	pq.add(new Patient("Kartik", 4));
	pq.add(new Patient("Yamini", 1));
	
	while(!pq.isEmpty())
		System.out.println(pq.poll());
}
}
