import java.io.FileWriter;
import java.io.IOException;

public class FileWiterDemo {

	public static void main(String[] args) throws IOException {
		FileWriter fr = new FileWriter("C:\\data\\text1.txt",true);
		String s= "File Writing Demo";
		fr.write(s);
		fr.close();
		System.out.println("Done");
	}

}
