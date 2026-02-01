package app;
import java.io.*;


import Staff.Emp;

public class SerilizationDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		
		Emp e = new Emp(11,"Ramesh",9879.76f);
		
		ObjectOutputStream objout = new ObjectOutputStream(new FileOutputStream("c:\\data\\emp.dat"));
		objout.writeObject(e);
		objout.close();
		System.out.println("Serilization Completed");
		
		ObjectInputStream objinput = new ObjectInputStream(new FileInputStream("c:\\data\\emp.dat"));
		 Object obj= objinput.readObject();
		 Emp e1=(Emp)obj;
		 System.out.println(e1);
				
			System.out.println("DeSerilization Completed");
		

	}

}