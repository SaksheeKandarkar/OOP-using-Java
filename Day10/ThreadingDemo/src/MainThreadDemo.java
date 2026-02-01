
public class MainThreadDemo {

	public static void main(String[] args) {
		System.out.println("Hello");
		Thread t = Thread.currentThread();//current executing thread
		System.out.println("Name of thread: "+ t.getName());
		System.out.println("Priority of thread: "+t.getPriority());
		
		
		System.out.println(Thread.MAX_PRIORITY);
		System.out.println(Thread.MIN_PRIORITY);
		System.out.println(Thread.NORM_PRIORITY);
		t.setName("My Main Thread");
		t.setPriority(8);
		System.out.println("Name of thread: "+ t.getName());
		System.out.println("Priority of thread: "+t.getPriority());
		
		
		
		
	}

}
