import java.lang.reflect.*;
import java.util.Iterator;
import mypack.Person;
public class ReflectionDemo {

	public static void main(String[] args) {
		
		try {
			
			//Class cls = Class.forName("java.lang.String");
			//Class cls = Class.forName("mypack.Person");
			
			mypack.Person p = new mypack.Person();
			Class cls = p.getClass();
			
			
			
			
			System.out.println(cls.getName());
			System.out.println(cls.getPackageName());
			System.out.println(cls.getSuperclass());
			
			System.out.println("\n --All Constructors--\n");
			Constructor[] conArr = cls.getConstructors();
			for (Constructor c:conArr)
			{
				System.out.println(c);
			}
			
			System.out.println("\n --All Methods--\n");
			Method[] methodArr = cls.getMethods();
			for (Method m:methodArr)
			{
				System.out.println(m);
			}
			
			
			System.out.println("\n --All Interfaces--\n");
			Class[] intrfaceArr = cls.getInterfaces();
			for (Class m:intrfaceArr)
			{
				System.out.println(m);
			}
			
			
			
			
			
		} catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
