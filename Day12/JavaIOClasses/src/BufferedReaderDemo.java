import java.io.*;
import java.io.IOException;


public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader("C:\\data\\Test.txt"),100);//56
		String s;
		while(true)
		{
			s= br.readLine();
			if(s==null)
				break;
			System.out.println(s);
		}
		
		br.close();

	}

}
