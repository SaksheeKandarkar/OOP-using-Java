
public class StringDemo {

	public static void main(String[] args) {
		String s="Welcome";
		String s1=new String("knowit");
		
		char[] charr= {'a','b','c'};
		
		String s3= new String(charr);
		
		System.out.println(s);
		System.out.println(s1);	
		System.out.println(s3);	
		System.out.println("-------------------------------");
		System.out.println(s.charAt(0));
		System.out.println(s.length());
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		System.out.println(s.indexOf("el"));
		System.out.println("-------------------------------");
		System.out.println(s.lastIndexOf("e"));
		System.out.println(s.substring(2));
		System.out.println(s.substring(2,4));
		System.out.println(s.concat("To India."));
		
		char[] charray= s.toCharArray();//convert string to character
		
		int lcnt=0,ucnt=0;
		for(char ch:charray)
		{
			System.out.println(ch);
			if(ch>=65 && ch<= 90)
				ucnt++;
			else if(ch>=97 && ch<=122)
				lcnt++;
			
		}
		System.out.println("Lowercase : "+lcnt +"\n"+ "Uppercase: "+ucnt);

	}

}
