class BankAccDemo{

public static void main(String[] args)
{
    BankAcc b;
    b= new BankAcc();
    b.display();
    System.out.println(b.getIntrest());


   BankAcc b1= new BankAcc(100,"Geeta",5000);
    b1.display();
    System.out.println(b1.getIntrest());


   BankAcc b2= new BankAcc(110,"Seeta",15000);
    b2.display();
    System.out.println(b2.getIntrest());

  BankAcc.updateInt_rate(7.5f);
  System.out.println(b1.getIntrest());
  System.out.println(b2.getIntrest());




}

}