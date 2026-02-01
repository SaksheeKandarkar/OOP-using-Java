package mypack;

public abstract class Shape {
	
	public Shape()
	{
		System.out.println("Shape Constructor");
	}
	
	public abstract void draw();
	
	
	public void display()
	{
		System.out.println("displaying Shape");
	}

}
