import java.util.Scanner;
class PersonDemo{

public static void main(String[] args)
{
   Scanner sc = new Scanner(System.in);
   
   System.out.println("Enter Name");
   String name = sc.nextLine();

   System.out.println("Enter Id");
   int id = sc.nextInt();

   System.out.println("Enter Mobile");
   long mb = sc.nextLong();

  Person p = new Person(id,name,mb);
  Person p1 = new Person();
System.out.println("-------------------------");
  p.display();
System.out.println("-------------------------");

  p1.display();

}
}