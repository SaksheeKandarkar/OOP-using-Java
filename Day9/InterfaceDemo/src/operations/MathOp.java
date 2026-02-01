package operations;

public class MathOp implements AllOperations {//MathOPerations,MathMoreOp{
	int no1,no2;
	
	
	public MathOp(int no1, int no2) {
		
		this.no1 = no1;
		this.no2 = no2;
	}

	public int add()
	{
		return  no1+no2;
	}
	
	
	
	public int subtract() {
		return no1-no2;
	}
	
	public int multiplication()
	{
		return  no1*no2;
	}
	
	
	
	public int division() {
		return no1/no2;
	}

}
