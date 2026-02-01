import java.io.*;

public class BufferedOutputStreamDemo {

	public static void main(String[] args) throws IOException {
		//FileOutputStream fr = new FileOutputStream("C:\\data\\text2.txt",true);
		BufferedOutputStream br = new BufferedOutputStream(new FileOutputStream("C:\\data\\text6.txt",true));
		String s= "File Writing Demo\n";
		br.write(s.getBytes());
		
		br.write("Second Line\n".getBytes());
		
		br.write("Third Line \n ".getBytes());
		
		br.flush();
		br.close();
		System.out.println("Done");
	}

}
