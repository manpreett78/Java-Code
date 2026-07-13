//Write a program with combination of loop and scanner class
package module1;

import java.util.Scanner;

public class Assignment56 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number for which you want to print the multiplication table :");
		int num = sc.nextInt();
		for (int i=1; i<=10;i++)
		{
			System.out.println("Multiplication Table for :" +num + "=" + num*i);
		}
		sc.close();
	}

}
