

public class A1 {
	int a;
	static int cnt =0;
	
	public int getA()
	{
		return a;
	}
	
	 class B
	{
		int b;
		
		public void print()
		{
			System.out.println(++cnt);
			System.out.println(a);
		}
	}

}
