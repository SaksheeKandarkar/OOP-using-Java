package ThreadingDemo;

public class PC1 extends Thread {
	Printer p;
	String document;
	
	public PC1(Printer p, String document) {
		this.p = p;
		this.document = document;
	}
	
	@Override
	public void run() {
		p.PrintDoc(document);
	}

}
