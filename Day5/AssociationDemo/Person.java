class Person{
 private int id;
 private String name;
 private Date dob;
 

public Person()
{
   this.id= 0;
   this.name="Default";
   //this.dob =new Date();
}

public Person(int id, String name,int dd, int mm, int yy)
{
   
   this.id= id;
   this.name=name;
   this.dob=new Date(dd,mm,yy);

}

public void display()
{
  System.out.println("Id :"+id+"\n Name: "+name+"\n Dob: ");
   dob.showDate();
}


}