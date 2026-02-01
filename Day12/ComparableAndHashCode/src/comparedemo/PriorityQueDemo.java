package comparedemo;
import java.util.*;

public class PriorityQueDemo {

	public static void main(String[] args) {
		PriorityQueue<Integer> pq= new PriorityQueue<>();
		pq.add(3);
		pq.add(1);
		pq.add(9);
		pq.add(6);
		pq.add(5);
		
		while(!pq.isEmpty())
		{
			System.out.println(pq.poll());
		}
		System.out.println("------------------------");
		
		PriorityQueue<String> pq1= new PriorityQueue<>();
		pq1.add("Ravi");
		pq1.add("Ovi");
		pq1.add("Abdul");
		pq1.add("Ameya");
		pq1.add("Yamini");
		
		for(String s:pq1)
		{
			System.out.println(s);
		}
		System.out.println("------------------------");
		
		while(!pq1.isEmpty())
		{
			System.out.println(pq1.poll());
		}
		
	}

}
