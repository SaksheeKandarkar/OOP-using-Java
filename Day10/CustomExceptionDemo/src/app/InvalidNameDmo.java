package app;

import java.util.Scanner;

public class InvalidNameDmo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String nm= sc.next();
		if(nm.charAt(0) >='A' && nm.charAt(0) <='Z')
		{
			for(int i =1;i<nm.length();i++)
			{
				if(nm.charAt(i) >='a' && nm.charAt(i) <='z')
					continue;
				else
					throw new InvalidNameException("all letters should be small case ");
				
			}
			
		}
		else
			throw new InvalidNameException("First letter should be capital");
		
		System.out.println("Welcome : "+nm);

	}

}
