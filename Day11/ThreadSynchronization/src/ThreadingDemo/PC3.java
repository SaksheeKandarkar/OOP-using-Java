package ThreadingDemo;

public class PC3 extends Thread {
	Printer p;
	String document;
	
	public PC3(Printer p, String document) {
		this.p = p;
		this.document = document;
	}
	
	@Override
	public void run() {
		p.PrintDoc(document);
	}

}