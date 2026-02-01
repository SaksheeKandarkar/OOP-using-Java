import java.io.*;
import java.io.IOException;

public class BufferedWiterDemo {

	public static void main(String[] args) throws IOException {
		BufferedWriter br = new BufferedWriter(new FileWriter("C:\\data\\text5.txt",true));
		String s= "File Writing Demo";
		br.write(s);
		br.newLine();
		br.write("Second Line");
		br.newLine();
		br.write("Third Line");
		
		br.flush();
		br.close();
		System.out.println("Done");
	}

}
