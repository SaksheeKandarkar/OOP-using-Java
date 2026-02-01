
public class Point {
	private int x,y;

	public Point(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}
	
	public Point() {
		
		this.x = 0;
		this.y = 0;
	}
	
	public String dispaly()
	{
		
		return "["+x+","+y+"] ";
	}

}
