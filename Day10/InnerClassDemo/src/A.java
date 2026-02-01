
public class A {
	int a;
	static int cnt =0;
	
	public int getA()
	{
		return a;
	}
	
	static class B
	{
		int b;
		
		public void print()
		{
			System.out.println(++cnt);
			//System.out.println(a); Error
		}
	}

}
