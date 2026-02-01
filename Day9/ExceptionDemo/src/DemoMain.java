import java.util.InputMismatchException;
import java.util.Scanner;

public class DemoMain {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	
		while(true) {
		try {
		
		
		System.out.println("Enter Two Numbers:");
		int a= sc.nextInt();
		int b= sc.nextInt();
		int res=(a/b);
		System.out.println(res);
		break;
		}
		catch(ArithmeticException ex)
		{
			System.err.println("Enter valid no");
		}
		catch (InputMismatchException e) {
			System.err.println("Enter valid no");
			sc.nextLine();
		}
		}
		
		
		 
	}

}
