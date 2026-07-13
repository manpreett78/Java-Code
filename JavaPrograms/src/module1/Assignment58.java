//Write a program to calculate grade based on marks:- 90+ A ; 75-89=B; 50-74=C, below 50 = Fail, must use if else and scanner class
package module1;

import java.util.Scanner;

public class Assignment58 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the marks so that grade can be assigned :");
		int marks = sc.nextInt();
		if (marks >= 90)
		{
			System.out.println("Your grade is A :" + marks);
		}
		else if (marks >=75 && marks <=89)
		{
			System.out.println("Your grade is B :" +marks);
		}
		else if (marks >= 50 && marks <=74)
		{
			System.out.println("Your grade is C :" +marks);
		}
		else
		{
			System.out.println("You Failed");
		}
		sc.close();
	}

}
