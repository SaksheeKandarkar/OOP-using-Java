class JaggedDemo{

public static void main(String[] args)
{
  int[][] arr1={{1,2,3,4},{10},{23,67,89}};

  int[][] arr= new int[3][];
        arr[0]=new int[]{1,2,3,4};
	arr[1]=new int[]{10};
	arr[2]=new int[]{23,67,89};

  for(int[] ar:arr1){
    for(int n:ar)
     {
 	System.out.print(n+"\t");
	}
      System.out.println();
}

  System.out.println("\n----------------------------------\n");

for(int[] ar:arr){
    for(int n:ar)
     {
 	System.out.print(n+"\t");
	}
      System.out.println();
}



}
}