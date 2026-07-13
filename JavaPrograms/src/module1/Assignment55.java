//Write a program to check whether a year is a century year(divisible by 100) by accepting runtime input
package module1;

import java.util.Scanner;

public class Assignment55 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the year in digit form like 2000 or 1999 :" );
		int year = sc.nextInt();
		if (year % 100 == 0)
		{
			System.out.println("The year is a century year :" + year);
		}
		else
		{
			System.out.println("The year is not a century year :" + year);
		}
		sc.close();
	}

}
