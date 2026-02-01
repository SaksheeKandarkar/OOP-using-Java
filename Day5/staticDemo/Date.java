class Date{
   int dd,mm,yy; //Atrribute/instance variables
   static int cnt=0;

 public void showDate()
 {
	System.out.println(dd+"-"+mm+"-"+yy);
 }


//Object Initializer Block
{
  System.out.println("1st object initializer block");
  cnt++;
  yy=2025;
}



//Default constructor/ no -args constructor
 public Date()
{
//cnt++;
  System.out.println("Default Constructor");

  dd=0;
  mm=0;
 // yy=0;
}


//Parametrised constructor
 public Date(int d,int m,int y)
 {
//cnt++;
  System.out.println("Parametrised Constructor");
  dd=d;
  mm=m;
 // yy=y;
}

//Copy constructor
 public Date(Date d)
{
//cnt++;
  System.out.println("copy Constructor");
  dd=d.dd;
  mm=d.mm;
 // yy=d.yy;
}

public void printCount()
{
  System.out.println("objects created: "+cnt);

}

}