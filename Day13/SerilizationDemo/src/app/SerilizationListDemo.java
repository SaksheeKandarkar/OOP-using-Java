package app;
import java.io.*;
import java.util.*;

import Staff.Emp;

public class SerilizationListDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		List<Emp> emplist = new  ArrayList<Emp>();
		emplist.add(new  Emp(11,"Ramesh",9879.76f));
		emplist.add(new  Emp(14,"Geeta",4879.76f));
		emplist.add(new  Emp(101,"Sujata",6879.76f));
		
		ObjectOutputStream objout = new ObjectOutputStream(new FileOutputStream("c:\\data\\emp.dat"));
		for(Emp e:emplist)
			objout.writeObject(e);
		
		objout.close();
		System.out.println("Serilization Completed");
		
		ObjectInputStream objinput = new ObjectInputStream(new FileInputStream("c:\\data\\emp.dat"));
		 
	while(true)
	{
		try {
		Object obj= objinput.readObject();
		 Emp e1=(Emp)obj;
		 System.out.println(e1);
		}catch (Exception e) {
			break;
		}
	}	
		 
			System.out.println("DeSerilization Completed");
		

	}

}