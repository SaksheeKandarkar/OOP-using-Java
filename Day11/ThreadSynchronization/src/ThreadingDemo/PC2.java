package ThreadingDemo;

public class PC2 extends Thread {
	Printer p;
	String document;
	
	public PC2(Printer p, String document) {
		this.p = p;
		this.document = document;
	}
	
	@Override
	public void run() {
		p.PrintDoc(document);
	}

}