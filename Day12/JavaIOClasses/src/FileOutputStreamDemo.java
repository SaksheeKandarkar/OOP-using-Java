import java.io.*;
import java.io.IOException;

public class FileOutputStreamDemo {

	public static void main(String[] args) throws IOException {
		FileOutputStream fr = new FileOutputStream("C:\\data\\text2.txt",true);
		String s= "File Writing Demo";
		fr.write(s.getBytes());
		fr.close();
		System.out.println("Done");
	}

}
