class Date{
  int dd,mm,yy; //Atrribute/instance variables

 public void showDate()
 {
	System.out.println(dd+"-"+mm+"-"+yy);
 }


//Default constructor/ no -args constructor
 public Date()
{
  dd=0;
  mm=0;
 yy=0;
}


//Parametrised constructor
 public Date(int d,int m,int y)
{
  dd=d;
  mm=m;
  yy=y;
}


}