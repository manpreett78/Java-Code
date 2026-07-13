//Write a program to call scanner class methods
package module1;

import java.util.Scanner;

public class Assignment30 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//nextInt()
		System.out.println("Enter an integer number of your choice :");
		int a = sc.nextInt();
		System.out.println("The integer number entered is :" + a);
		
		//nextByte()
		
		System.out.println("Enter a number which fits the byte datatype");
		byte b = sc.nextByte();
		System.out.println("The entered byte number is :" +b);
		
		//nextShort()
		
		System.out.println("Enter a number which fits the Short datatype");
		short c = sc.nextShort();
		System.out.println("The entered short number is :" + c);
		
		//nextLong()
		System.out.println("Enter a number which fits the long datatype");
		long d = sc.nextLong();
		System.out.println("The entered long number is :" + d);
		
		//nextDouble()
		System.out.println("Enter a number which is of double datatype");
		double e = sc.nextDouble();
		System.out.println("The entered double number is :" + e);
		
		//nextFloat()
		System.out.println("Enter a number which is of float datatype");
		float f = sc.nextFloat();
		System.out.println("The entered float number us :" + f);
		
		//nextBoolean()
		System.out.println("Enter a boolean value true or false");
		boolean g = sc.nextBoolean();
		System.out.println("The boolean value entered is :" + g);
		
		//next()
		System.out.println("Enter a string of your choice");
		String h = sc.next();
		System.out.println("The entered string is :" + h);
		sc.nextLine(); //Consume leftover newline
		//nextLine()
		
		System.out.print("Enter a string value of your choice");
		String i = sc.nextLine();
		sc.nextLine(); //Consume leftover newline
		System.out.println("The entered string is :" + i);
		
		//close
		sc.close();
	}

}
