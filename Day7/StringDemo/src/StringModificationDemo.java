
public class StringModificationDemo {

	public static void main(String[] args) {
		String s="Welcome";
		String res="";
		//StringBuilder sb = new StringBuilder(res);
		StringBuffer sb = new StringBuffer(res);
		
		for(int i =0 ; i<s.length();i++)
			if(!(s.charAt(i)=='a' || s.charAt(i)=='e'|| s.charAt(i)=='i'||s.charAt(i)=='o' ||s.charAt(i)=='u'))
			{
				sb.append(s.charAt(i));
			}
		
		res = new String(sb);
			
	
	System.out.println(res);
	}
	

}
