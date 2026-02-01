
package app;

import java.util.Scanner;

public class CustomExceptionDemo {

	public static void main(String[] args) {
		try {
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		if(age<18)
			throw new InvalidAgeException("Invalid age");
		}catch(InvalidAgeException ex)
		{
			System.out.println(ex);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		finally {
			System.out.println("I am always Executed");
		}
	}

}
