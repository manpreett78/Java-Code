//Write a program to check whether a number is even or odd using runtime input and if else block
package module1;

import java.util.Scanner;

public class Assignment51 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of your choice greater than 0");
		int num = sc.nextInt();
		if (num % 2 == 0)
		{
			System.out.println("The entered number is an even number :" +num);
		}
		else
		{
			System.out.println("The entered number is an odd number :" +num);
		}
		sc.close();
	}

}
