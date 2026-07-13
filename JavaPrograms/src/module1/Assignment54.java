//Write a program to check whether a person is eligible for a senior citizen discount by accepting runtime input (age >=60)
package module1;

import java.util.Scanner;

public class Assignment54 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age :");
		int age = sc.nextInt();
		if (age >=60)
		{
			System.out.println("You are a senior citizen and is eligible for discount");
		}
		else
		{
			System.out.println("You are not eligible for discount as your age is less than 60 years");
		}
		sc.close();
	}

}
