import java.util.Scanner;
class Student{

private int id;
private String name;
private float[] subject;

public Student()
{
   id=0;
   name="";
   subject= new float[3];
}
 
public Student(int id, String name, int size)
{
   this.id=id;
   this.name=name;
   subject= new float[size];
   
  Scanner sc= new Scanner(System.in);
  System.out.println("Enter marks for "+size+ "Subjects for " + name);
  for(int i=0;i<size;i++)
 	subject[i]= sc.nextFloat();

}
 
public void display()
{
float tot=0.0f;
   for(float marks:subject)
        tot += marks;
   System.out.println(id +"   "+ name+ " "+ tot );

}



}