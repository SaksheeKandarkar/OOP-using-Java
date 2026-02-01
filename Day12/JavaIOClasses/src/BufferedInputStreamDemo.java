import java.io.*;
public class BufferedInputStreamDemo {

	public static void main(String[] args) throws IOException {
		BufferedInputStream br = new BufferedInputStream(new FileInputStream("C:\\data\\Test.txt"),100);//56
		int s;
		while(true)
		{
			s= br.read();
			if(s==-1)
				break;
			System.out.print((char)s);
		}
		
		br.close();

	}

	

}

