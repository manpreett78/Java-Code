//Write a program to check whether a number is between 10 and 50 using scanner class to accept runtime input
package module1;

import java.util.Scanner;

public class Assignment57 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of your choice :");
		int num = sc.nextInt();
		if(num >10 && num <=50)
		{
			System.out.println("The entered number is between 10 and 50 :" + num);
		}
		else
		{
			System.out.println("The entered number is not between 10 and 50 :" + num);
		}
		sc.close();
	}

}
