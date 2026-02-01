
public class Line {
private Point[] parr;

public Line()
{
	parr= new Point[2];
	parr[0]= new Point();
	parr[1]= new Point();
}

public Line(int x,int y, int x1,int y1)
{
	parr= new Point[2];
	parr[0]= new Point(x,y);
	parr[1]= new Point(x1,y1);
}

 public String displayLine()
 {
	 String s="Line is having ";
	 for(Point p:parr)
		 s+=p.dispaly();
	 return s;
 }
	
}
