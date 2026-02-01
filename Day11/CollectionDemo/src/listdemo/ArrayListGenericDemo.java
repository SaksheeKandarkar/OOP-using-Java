package listdemo;

import java.util.*;


public class ArrayListGenericDemo {

	public static void main(String[] args) {
		//ArrayList<String> ar = new ArrayList<String>();//Default 10
		
		
		//List<String> ar = new ArrayList<String>();
		List<String> ar = new LinkedList<String>();
		//ArrayList<String> ar1 = new ArrayList<String>(30); //Capacity
		
		
		ar.add("Suresh");	
		ar.add("Ramesh");
		ar.add("Ovi");
		ar.add("Vidula");
		
		//Duplicate elements
		ar.add("Ovi");
		ar.add("Vidula");
		
		//System.out.println(ar);
		
		ar.add(1,"Kartik");//inserting value at perticular index
		
		System.out.println("\n return the present at index 2 : "+ar.get(2)); //return the present at index 2
		
		
		//System.out.println("\n ArrayList: ");
		//System.out.println(ar);
		System.out.println("Is Ramesh present: " + ar.contains("Ramesh"));
		System.out.println("Index of Ramesh : " + ar.indexOf("Ramesh"));
		System.out.println("Index of Ovi : " + ar.indexOf("Ovi"));
		System.out.println("Lastindexof of Ovi : " + ar.lastIndexOf("Ovi"));
		
		ar.remove(1); //index based removal
		System.out.println("After Removal: ");
		System.out.println(ar);
		
		ar.remove("Vidula");//object based removal
		System.out.println("After Removal: ");
		System.out.println(ar);

		//ArrayList<String> ar1= (ArrayList<String>) ar.clone();
		//int index1 = Collections.binarySearch(ar, "Ramesh");
		//System.out.println("\n Ramesh is present at : "+ index1);//negative output
		
		/*
		
		System.out.println("\n Sorted ArrayList: ");
		Collections.sort(ar);
		System.out.println(ar);
		
		int index = Collections.binarySearch(ar, "Ramesh");
		System.out.println("\n Ramesh is present at : "+ index);
		
		
		System.out.println("\n Reverse ArrayList: ");
		Collections.reverse(ar);
		System.out.println(ar);
		
		System.out.println(ar.size()); //no of elements
		ar.clear(); //Remove all elements
		System.out.println(ar.size()); //no of elements
		*/
		
	//Print arraylist
		//1.
		System.out.println("\n ArrayList: ");
		System.out.println(ar);
		//2. 
		System.out.println("\n Smartfor loop: ");
		for(String s:ar)
			System.out.println(s);
		
		//3.
		System.out.println("\n Itertor: ");
		Iterator<String> siter = ar.iterator(); 
		while(siter.hasNext())
	    	 System.out.println(siter.next());
		
		
		     //4.
				System.out.println("\n ListItertor: ");
				ListIterator<String> siterlist = ar.listIterator();
				//Go till end of collection
				while(siterlist.hasNext())
					siterlist.next();
				
				while(siterlist.hasPrevious())
			    	 System.out.println(siterlist.previous());
				
				
		
		
		
		
	}

}
