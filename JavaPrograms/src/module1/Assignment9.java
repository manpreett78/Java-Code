//Write a program to create static methods along with main methods that performs to calculate Area and Circumference of a Square, Rectangle, triangle and circle

package module1;

public class Assignment9 {

	static void square()
	{
		double side = 10.5;
		double square_area = side * side;
		double square_circum = 4 * side;
		System.out.println("The Area of a Square is :" +square_area);
		System.out.println("The Circumference of a Square is :" +square_circum);
	}
	
	static void traingle()
	{
		double base = 5.5;
		double side1 = 6.5;
		double side2 = 6.5;
		double triangle_area = 0.5 * base * side1;
		double triangle_circum = base + side1 + side2;
		System.out.println("The Area of a Triangle is :" +triangle_area);
		System.out.println("The Circumference of a Triangle is :" +triangle_circum);
	}
	
	static void rectangle()
	{
		double length = 7.5;
		double width = 5.5;
		double rectangle_area = length * width;
		double rectangle_circum = 2 * (length + width);
		System.out.println("The Area of Rectangle is :" +rectangle_area);
		System.out.println("The Circumference of Rectangle is :" +rectangle_circum);
	}
	
	static void circle()
	{
		double radius = 5.4;
		double circle_area = Math.PI * radius * radius;
		double circle_circum = 2 * Math.PI * radius;
		System.out.println("The Area of a Circle is :" +circle_area);
		System.out.println("The Circumference of a Circle is :" +circle_circum);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a Main method");
		square();
		traingle();
		rectangle();
		circle();
		
		
	}
}
