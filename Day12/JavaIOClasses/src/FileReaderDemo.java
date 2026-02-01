import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {

	public static void main(String[] args) throws IOException {
		FileReader fr = new FileReader("C:\\data\\Test.txt");
		int i;
		while(true)
		{
		
			i= fr.read();
			if(i==-1)
				break;
			System.out.print((char)i);
			
		}
		fr.close();

	}

}
