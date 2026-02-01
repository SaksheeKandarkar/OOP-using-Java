class DateDemo{
  public static void main(String[] args)
{
  Date d; //reference
  d= new Date();
  System.out.println("object created");
  d.showDate();
  System.out.println("-------------------------");
/*d.dd=10;
  d.mm=7;
  d.yy=56;
  d.showDate();*/
  
 d.printCount();

Date d1= new Date(23,4,1959);
d1.showDate();
System.out.println("-------------------------");

Date d2= new Date(3,4,2009);
d2.showDate();
  
d2.printCount();

System.out.println("-------------------------");
Date d3=new Date(d1); //will call copy constructor
//Date d3= d1;
//d1.dd=5;
d1.showDate();
d3.showDate();

d3.printCount();

}
}