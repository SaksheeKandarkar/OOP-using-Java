import java.io.*;
public class FileInputStreamDemo {

	public static void main(String[] args) throws IOException {
		FileInputStream fr = new FileInputStream("C:\\data\\Test.txt");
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

