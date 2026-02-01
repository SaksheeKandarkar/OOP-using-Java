
public class MyClassDemo {

	public static void main(String[] args) throws InterruptedException {
		//Using Thread class
		/*
		 
		 MyClass obj = new MyClass();
		obj.setName("Child Thread");
		obj.start();
		
		for(int i=1001;i<2000;i++) {
			System.out.println(Thread.currentThread().getName() + " : "+i);
			Thread.sleep(300);
		}
		
		*/
		//Using Runnable interface
		MyClass1 obj = new MyClass1();
		//obj.setName("Child Thread");
		//obj.start();
		Thread t = new Thread(obj,"Child Thread ");
		t.start();
				
		for(int i=1001;i<2000;i++) {
			System.out.println(Thread.currentThread().getName() + " : "+i);
			Thread.sleep(300);
		}
		
	}

}
