package mypack;

public class MainClass {

	public static void main(String[] args) {
		DemoClass d= new DemoClass();
		System.out.println(d.isPositive(23));
		d.show();
		
		DemoInterface.display();
         System.out.println(DemoClass.PI);
         System.out.println(DemoInterface.PI);
         //DemoInterface.PI=100.5f;
         
	}

}
