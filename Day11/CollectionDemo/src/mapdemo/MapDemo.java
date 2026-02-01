package mapdemo;

import java.util.*;

public class MapDemo {

	public static void main(String[] args) {
		//Map<Integer,String> mapobj = new HashMap<Integer,String>();
		//{34=Atul, 3=Ramesh, 100=Yusuf, 5=Ovi, 7=Vidula, 9=Ameya, 12=Suresh}
		
		//Map<Integer,String> mapobj = new LinkedHashMap<Integer,String>();
		//{12=Suresh, 3=Ramesh, 5=Ovi, 7=Vidula, 9=Ameya, 100=Yusuf, 34=Atul}
		
		Map<Integer,String> mapobj = new TreeMap<Integer,String>();
		//{3=Ramesh, 5=Ovi, 7=Vidula, 9=Ameya, 12=Suresh, 34=Atul, 100=Yusuf}
		
		mapobj.put(12,"Suresh");	
		mapobj.put(3,"Ramesh");
		mapobj.put(5,"Ovi");
		mapobj.put(7,"Vidula");
		mapobj.put(9,"Ameya");
		mapobj.put(100,"Yusuf");
		mapobj.put(34,"Atul");
		
		
		System.out.println(mapobj);
		
		
		System.out.println(mapobj.containsKey(7));
		
		System.out.println(mapobj.containsValue("Ameya"));
		
		System.out.println(mapobj.keySet());
		
		System.out.println(mapobj.get(100));
		
		
			
			
		
	}

}
