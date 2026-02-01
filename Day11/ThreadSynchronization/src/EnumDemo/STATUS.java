package EnumDemo;

public enum STATUS {
	
	COMPLETED(10),INPROGRESS(20),NOTSTARTED(30);
	private int val;
	private STATUS(int i) {
		val=i;
	}
   
	public int getVal()
	{
		return val;
	}
	 
}
