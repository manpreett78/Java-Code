//Write a program to check person can vote only if he/she is 18 or above and should not vote if age is less using runtime input
package module1;

import java.util.Scanner;

public class Assignment50 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age of a person to check if he/she is eligible to vote :");
		int age = sc.nextInt();
		if (age>=18)
		{
			System.out.println("You are eligible to vote, because your age is :" + age);
		}
		else
		{
			System.out.println("You are not eligible to vote as your age is less than 18 :" + age);
			
		}
		sc.close();
	}

}
