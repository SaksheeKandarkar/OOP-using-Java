class StudentDemo{
public static void main(String[] args)
{
   Student s= new Student();
   s.display();

  System.out.println("\n----------------------------------\n");

   Student s1= new Student(12,"Ramesh",4);   
   s1.display();

  System.out.println("\n----------------------------------\n");

   Student s2= new Student(2,"Radha",2);   
   s2.display();

}

}