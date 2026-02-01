import java.util.Scanner;
class InputDemo{
public static void main(String[] args)
{
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter Id");
   int id = sc.nextInt();

   System.out.println("Enter salary");
   float sal = sc.nextFloat();

   System.out.println("Enter Name");
   String  name = sc.next();
   
   System.out.println("Enter Boolean");
   boolean  b = sc.nextBoolean();

  sc.nextLine();
  System.out.println("Enter Address");
   String  add = sc.nextLine();

  System.out.println("Enter Gender");
  char  gender = sc.next().charAt(0);

  System.out.println(id+" " +sal+" " +name+" " +b+" " +add+" " +gender);

}

}