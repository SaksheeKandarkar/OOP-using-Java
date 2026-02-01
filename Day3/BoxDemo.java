class BoxDemo{
public static void main(String[] args)
{
   Box b= new Box(2,4,5);
   b.displayBox();
   b.calculateVolume();
 System.out.println("---------------------------------------" );
   b.setH(-3);
 b.displayBox();
   b.calculateVolume();
System.out.println("---------------------------------------" );
System.out.println("Length is"+ b.getL());

}
  
}