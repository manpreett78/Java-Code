//Write a program on IF Block
package module1;

import java.util.Scanner;

public class Assignment47 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		
		if (num>=0)
		{
			System.out.println("Number is positive number");
		}
		sc.close();
	}

}
