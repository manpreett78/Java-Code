//Write a program to calculate Area and Circumference of a Square, Traingle, Rectangle, and circle using Math class
package module1;

public class Assignment31 {
	public static void main(String[] args) {
		
		//Area and circumference of a Square
		
				double square_side = 6.5;
				double area_square = square_side * square_side;
				double circum_square = 4 * square_side;
				System.out.println("The Area of a Square is:" +area_square);
				System.out.println("The Circumference of a Square is:" +circum_square);
				
				//Area and Circumference of a triangle
				
				double triangle_base = 5.5;
				double triangle_height = 6.5;
				double triangle_side3 = 4.5;
				double triangle_area = 0.5 * triangle_base * triangle_height;
				double triangle_circum = triangle_base + triangle_height + triangle_side3;
				System.out.println("The Area of a triangle is :" +triangle_area);
				System.out.println("The Circumference of a triangle is :" +triangle_circum);
				
				//Area and Circumference of a Rectangle
				
				double rectangle_height = 6.6;
				double rectangle_width = 5.5;
				double rectangle_area = rectangle_height * rectangle_width;
				double rectangle_circum = 2 * (rectangle_height + rectangle_width);
				System.out.println("The Area of a rectangle is :" +rectangle_area);
				System.out.println("The Circumference of a rectangle is :" +rectangle_circum);
				
				//Area and Circumference of a Circle
				
				double circle_radius = 5.4;
				double circle_area = Math.PI * circle_radius * circle_radius;
				double circle_circum = 2 * Math.PI * circle_radius;
				System.out.println("The Area of the Circle is :" +circle_area);
				System.out.println("The circumference of a Circle is :" +circle_circum);
			}
	}


