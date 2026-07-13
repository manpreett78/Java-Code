//Write a program to calculate simple interest and check if it is greater than 1000, must use math class and scanner class
package module1;

import java.util.Scanner;

public class Assignment53 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Principal Amount :");
		double d1 = sc.nextDouble();
		System.out.println("Enter the time :");
		int t1 = sc.nextInt();
		System.out.println("Enter the rate :");
		double r1 = sc.nextDouble();
		double SI = d1*t1*r1/100;
		double b1 = Math.max(SI, 1000);
		if ( b1 >1000)
				{
			System.out.println("SI is greater :" + SI);
				}
		else
		{
			System.out.println("SI is less than 1000 :" + SI);
		}
		sc.close();
	}

}
