
import java.io.*;
public class AcceptInputFromUser {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		//int i = br.read();
		//System.out.println(i + " : "+((char)i) );
		
		System.out.println("Enter id");
		String s= br.readLine();
		int i=Integer.parseInt(s);
		
		System.out.println("Enter name");
		String name= br.readLine();
		
		
		System.out.println("Enter Salary");
		String sl= br.readLine();
		float sal=Float.parseFloat(sl);
		
		
		System.out.println("Enter mobile");
		String sm= br.readLine();
		long mobile=Long.parseLong(sm);
		
		System.out.println(i + " "+ name+ " "+sal +" "+mobile);
		
		
		br.close();
		
		
	}

}
