class Prime{

public static void main(String[] args)
{
boolean flag;
   for(int no =11; no<=99;no++)
	{ flag=true;
		for(int i= 2; i<=no/2;i++)
		{
			if(no%i==0)
			{
				flag=false;
				break;
			}//if
		}//inner for
		if(flag) //if(flag==true)
                  System.out.println(no);

	}//outer for
    
}//main

}//class	






