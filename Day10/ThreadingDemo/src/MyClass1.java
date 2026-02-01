
public class MyClass1 implements Runnable{

	@Override
	public void run() {
		for(int i =1;i<1000;i++)
		{
			System.out.println(Thread.currentThread().getName() + " : "+i);
			
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
