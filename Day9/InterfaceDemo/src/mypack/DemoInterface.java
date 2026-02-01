package mypack;

public interface DemoInterface {
	float PI=3.14f;
	
	boolean isPositive(int no); //abstract
	
	default void show() //Default Method
	{
		System.out.println("Not mandatory to implement");
		show1();
	}
	
	private void show1()
	{
		System.out.println("only available within interface");
	}
	
	static void display()//static
	{
		System.out.println("Static Method can call using Interface Name");
	}
	

}
