class Person{
 private int id;
 private String name;
 private long mobile;
 private static int cnt;

public Person()
{
   cnt++;
   this.id= cnt;
   this.name="Default";
   this.mobile=0;
}

public Person(String name, long mobile)
{
   cnt++;
   this.id= cnt;
   this.name=name;
   this.mobile=mobile;

}

public void display()
{
  System.out.println("Id :"+id+"\n Name: "+name+"\n Mobile: "+mobile);
}


}