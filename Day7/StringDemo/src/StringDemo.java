
public class StringDemo {

	public static void main(String[] args) {
		
	String s = "Hi";
	String s1 = new String("Hi");
	String s2 = "Hi";
	String s3 = "hi";
	
	
	System.out.println(s==s1);//false
	System.out.println(s==s2);	//true
	System.out.println("--------------------------------");
	System.out.println(s.equals(s1));
	System.out.println(s.equals(s2));
	
	System.out.println("--------------------------------");
	System.out.println(s.equals(s3));
	System.out.println(s.equalsIgnoreCase(s3));//Ignore the case 
	System.out.println("--------------------------------");
	System.out.println(s.compareTo(s2));//0
	System.out.println(s.compareTo(s3)); //-32
	System.out.println(s3.compareTo(s));// 32
	
	
	
	
	}

}
