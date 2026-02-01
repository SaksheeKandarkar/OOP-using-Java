package app;

import java.util.Scanner;

import mypack.*;

public class ShapeDemo {

	public static void main(String[] args) {
		/*
		Shape sh = new Shape();
		sh.draw();
		sh.display();
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		Rectangle r = new Rectangle();
		r.draw();
		r.display();
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		Circle c = new Circle();
		c.draw();
		c.display();
		*/

		/*
		//polumorphic variable
		Shape sh ;
		sh= new Shape();
		sh.draw();
		sh.display();
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		sh = new Rectangle(); //upcasting and dynamic binding
		sh.draw();
		sh.display();
		
		
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		sh = new Circle();
		sh.draw();
		sh.display();
		//Downcast
		((Circle)sh).perimeter();
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		
		System.out.println(sh instanceof Circle);
		System.out.println(sh instanceof Rectangle);
		
	//	((Rectangle)sh).calculateArea(); //Error 
		
		*/
		
		Shape[] arr = new Shape[3];
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Enter Type:");
			String type= sc.next();
			switch(type)
			{
			case "Shape":
				arr[i]= new Shape();
				break;
			case "Circle":
				arr[i]= new Circle();
				break;
			case "Rectangle":
				arr[i]= new Rectangle();
				break;
			}
			
		}
		
		for(Shape sh:arr)
		{
			sh.draw();
			//if (sh instanceof Circle)
				((Circle)sh).perimeter();
			//if (sh instanceof Rectangle)
				((Rectangle)sh).calculateArea();
			
		}
		
		
		
		
	}

}
