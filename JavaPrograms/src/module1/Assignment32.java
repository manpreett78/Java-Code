//Write a program to calculate Area and Circumference for Square, Traingle, Rectangle and circle using scanner class
package module1;

import java.util.Scanner;

public class Assignment32 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		//Area and circumference of a Square
				System.out.println("Enter the side of the square :");
				double square_side = sc.nextDouble();
				double area_square = square_side * square_side;
				double circum_square = 4 * square_side;
				System.out.println("The Area of a Square is:" +area_square);
				System.out.println("The Circumference of a Square is:" +circum_square);
				
				//Area and Circumference of a triangle
				System.out.println("Enter the base of the traingle");
				double triangle_base = sc.nextDouble();
				System.out.println("Enter the height of the traingle");
				double triangle_height = sc.nextDouble();
				System.out.println("Enter the 3rd side of the traingle");
				double triangle_side3 = sc.nextDouble();
				double triangle_area = 0.5 * triangle_base * triangle_height;
				double triangle_circum = triangle_base + triangle_height + triangle_side3;
				System.out.println("The Area of a triangle is :" +triangle_area);
				System.out.println("The Circumference of a triangle is :" +triangle_circum);
				
				//Area and Circumference of a Rectangle
				System.out.println("Enter the height of the rectangle");
				double rectangle_height = sc.nextDouble();
				System.out.println("Enter the width of the rectangle");
				double rectangle_width = sc.nextDouble();
				double rectangle_area = rectangle_height * rectangle_width;
				double rectangle_circum = 2 * (rectangle_height + rectangle_width);
				System.out.println("The Area of a rectangle is :" +rectangle_area);
				System.out.println("The Circumference of a rectangle is :" +rectangle_circum);
				
				//Area and Circumference of a Circle
				System.out.println("Enter the radius of the circle");
				double circle_radius = sc.nextDouble();
				double circle_area = Math.PI * circle_radius * circle_radius;
				double circle_circum = 2 * Math.PI * circle_radius;
				System.out.println("The Area of the Circle is :" +circle_area);
				System.out.println("The circumference of a Circle is :" +circle_circum);
				
				sc.close();
			}
		
	}

