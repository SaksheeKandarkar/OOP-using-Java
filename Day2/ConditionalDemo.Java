class ConditionalDemo{

public static void main(String[] args)
{
  int a=112,b=23,c=117;
  if(a>b && a>c)
	System.out.println(a);
  else if (b>c)
	System.out.println(b);
  else
    System.out.println(c);
System.out.println("------------------------------");

if(a>b)
{
  if(a>c)
     System.out.println(a);
  else
	System.out.println(c);
}
else if(b>c)
   System.out.println(b);
else
   System.out.println(c);

System.out.println("---------------------");
int res = a>b?(a>c?a:c):(b>c?b:c);
System.out.println(res);


}

}