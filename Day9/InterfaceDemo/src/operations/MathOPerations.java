package operations;

public interface MathOPerations {
	int add();
	int subtract();

}

interface MathMoreOp {
	int multiplication();
	int division();

}

interface AllOperations extends MathOPerations,MathMoreOp
{
	default void MathAllOpOnSingleNo(int no)
	{
		isPositive(no);
		
		
		isOdd(no);
		
		
		
	}
	private void isOdd(int no) {
		if(no%2==0) {
			System.out.println("Even");
		}
		else
			System.out.println("Odd");
	}
	
	private void isPositive(int no)
	{
		if(no>0) {
			System.out.println("Positive");
		}
		else
			System.out.println("Negative");
	}
}


