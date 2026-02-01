
public class MultipleThreadDemo {

	public static void main(String[] args) throws InterruptedException {
		MyClass m1= new MyClass();
		m1.start();
		
		MyClass m2= new MyClass();
		m2.start();
		
		MyClass m3= new MyClass();
		m3.start();
		
		m1.setName("Child1");
		m2.setName("Child2");
		m3.setName("Child3");
		
		m1.join();
		m2.setPriority(10);
		m2.join();
		m3.join();
		System.out.println("End Of Main");
		
		
	}

}
