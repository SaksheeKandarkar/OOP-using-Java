//package app;

public class Calculation {
	public static int  Add(int a, int b)
	{
		return (a+b);
	}
	
	public static void Add(float a, float b)
	{
		System.out.println(a+b);
	}
	
	public static void Add(float a, float b,float c)
	{
		System.out.println(a+b+c);
		
	}
	

	public static void main(String[] args) {
		System.out.println(Add(12,4));
		Add(12.2f,4.5f);
		Add(1.25f,4.78f,56.7f);
		
	}

}
