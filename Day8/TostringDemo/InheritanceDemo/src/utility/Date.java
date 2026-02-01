package utility;

public class Date {
	private int dd,mm,yy;

	public Date(int dd, int mm, int yy) {
		
		this.dd = dd;
		this.mm = mm;
		this.yy = yy;
	}
	
	public Date() {
	
		this.dd = 0;
		this.mm = 0;
		this.yy = 0;
	}
	
	public String toString()
	{
	  return dd+"-"+mm+"-"+yy;
	}
	
	public String showDate(char ch)
	{
	  return ""+dd+ch+mm+ch+yy;
	}
	
	
	

}
