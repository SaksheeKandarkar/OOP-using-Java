package app;

import java.util.Scanner;

import mypack.*;

public class ShapeDemo {

	public static void main(String[] args) {
		
		Shape[] arr = new Shape[3];
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Enter Type:");
			String type= sc.next();
			switch(type)
			{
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
			if (sh instanceof Circle) {
				sh.display();
				((Circle)sh).perimeter();
			}
			if (sh instanceof Rectangle) {
				sh.display();
				((Rectangle)sh).calculateArea();
			}
			
		}
		
		
		
		
	}

}
