import java.io.*;

public class FileDemo {

	public static void main(String[] args) {
		File f=  new File("C:\\data\\text6.txt");
		System.out.println(f.exists());
		if(f.exists())
		{
			System.out.println(f.isDirectory());
			System.out.println(f.canExecute());
			System.out.println(f.isHidden());
			System.out.println(f.length());
		
		}
		
		File f1= new File("C:\\data");
		if(f1.exists())
		{
			if(f1.isDirectory())
			for(File ff :f1.listFiles())
				System.out.println(ff.getName());
		
		}

	}

}
