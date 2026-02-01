package app;

public class FinalDemo {
public static void main(String[] args) {

	 final float PI=3.14f;
	 int r =5;
	 System.out.println(PI*r*r);
	 // PI=3.1416f; //Error can not modify
	 r=15;
	 System.out.println(PI*r*r);

}
}
