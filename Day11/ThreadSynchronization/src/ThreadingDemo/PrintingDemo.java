package ThreadingDemo;

public class PrintingDemo {

	public static void main(String[] args) {
		
		Printer p = new Printer();
		PC1 m1= new PC1(p,"Doc1");
		PC2 m2= new PC2(p,"Doc2");
		PC3 m3= new PC3(p,"Doc3");
		m1.start();
		m2.start();
		m3.start();

	}

}
