class Person{
 private int id;
 private String name;
 private long mobile;

public Person()
{
  this(0,"no name",0l);
}

public Person(int id, String name, long mobile)
{
   this.id= id;
   this.name=name;
   this.mobile=mobile;

}

public void display()
{
  System.out.println("Id :"+id+"\n Name: "+name+"\n Mobile: "+mobile);
}


}