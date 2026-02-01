package ThreadingDemo;

public class Printer {
	
	public  void PrintDoc(String docname)
	{
		synchronized(this) {
		for(int i=0;i<=10;i++) {
			System.out.println("Printing "+docname);
			
			
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		}
	}

}
