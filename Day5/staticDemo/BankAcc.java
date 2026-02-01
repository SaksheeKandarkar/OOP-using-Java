class BankAcc{

private int acno;
private String name;
private double balance;
private static float int_rate;

static{
System.out.println("Static block executed");
int_rate=4.5f;
}


public BankAcc(){
 acno=0;
name="No Name";
balance=0;
}

public BankAcc(int acno,String nm, double balance){
 this.acno=acno;
 this.name=nm;
 this.balance=balance;
}

public void display()
{
  System.out.println("Accno: "+acno+" Name: "+name+"Balance "+ balance);

}

public double getIntrest()
{
   return balance*int_rate/100;
}


public static void updateInt_rate(float newrate)
{
  int_rate= newrate;
}

}