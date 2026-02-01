import java.util.Scanner;
class Array2DDemo{

public static void main(String[] args)
{
  int[][] arr= new int[3][2];
  int[][] arr1= {{100,200},{300,400}};
  
 System.out.println(arr.length); //no of rows
 System.out.println(arr1.length);//no of rows

  for(int i=0;i<arr.length;i++){
        for(int j=0;j<2;j++){
	 System.out.print(arr[i][j]+"\t");
	}
	System.out.println();
}
        



 System.out.println("\n ---------------------------");

  for(int[] n:arr1){
       for(int ele:n){
 	System.out.print(ele+"\t");
}
      System.out.println();
}





 System.out.println("\n ---------------------------");
int[][] arr2=new int[3][2];
Scanner sc = new Scanner(System.in);
for(int i=0; i< arr2.length;i++){
   for(int j=0;j<2;j++){
   arr2[i][j]=sc.nextInt();
}
}
System.out.println("\n ---------------------------");

for(int i=0;i<arr2.length;i++){
        for(int j=0;j<2;j++){
	 System.out.print(arr2[i][j]+"\t");
	}
	System.out.println();
}
}

}