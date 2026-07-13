//Write a program on IF Else block
package module1;

import java.util.Scanner;

public class Assignment48 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of your choice :");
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
