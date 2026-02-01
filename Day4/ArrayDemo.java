import java.util.Scanner;
class ArrayDemo{

public static void main(String[] args)
{
  int[] arr= new int[]{10,20,30,40,50};
  int[] arr1= {100,200,300,400};
  
 System.out.println(arr.length);
 System.out.println(arr1.length);

  for(int i=0;i<arr.length;i++)
	 System.out.print(arr[i]+"\t");

 System.out.println("\n ---------------------------");

  for(int n:arr1)
 	System.out.print(n+"\t");

int[] arr2=new int[3];
Scanner sc = new Scanner(System.in);
for(int i=0; i< arr2.length;i++)
   arr2[i]=sc.nextInt();

System.out.println("\n ---------------------------");

  for(int n:arr2)
 	System.out.print(n+"\t");

}

}