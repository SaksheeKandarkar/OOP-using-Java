class Box{
  private int l, b,h;
  
public Box()
{
	l=b=h=0;
}
  
public Box(int ln, int br, int ht)
{
	l=ln ;
        b=br;
        h=ht;
}
  
public void calculateVolume()
{
 System.out.println("Volume" +(l*b*h));
}

public void displayBox()
{
 System.out.println("length : "+l +"Breadth : "+b+"Height : "+h );
}

public int getL()
{
return l;
}

public int getB()
{
return b;
}

public int getH()
{
return h;
}

public void setH(int ht)
{
if(ht<=0)
{
 System.out.println("Wrong value" );
}
else
h=ht;
}

public void setL(int ln)
{
l=ln;
}

public void setB(int br)
{
b=br;
}

}