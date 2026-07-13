//Write a program to find the largest of 2 numbers using scanner class
package module1;

import java.util.Scanner;

public class Assignment59 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number :");
		double num1 = sc.nextDouble();
		System.out.println("Enter the second number :");
		double num2 = sc.nextDouble();
		double largest_num = Math.max(num1, num2);
		if(largest_num == num1 && largest_num > num2)
		{
			System.out.println("Number 1 is the largest number :" + num1);
		}
		else
		{
			System.out.println("Number 2 is the largest number :" + num2);
		}
		sc.close();
	}

}
