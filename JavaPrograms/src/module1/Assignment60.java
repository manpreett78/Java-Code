//Write a program to calculate electricity bill: If units <=100 -> 5/unit; if units >100 ->10/unit, must use scanner class to accept runtime input
package module1;

import java.util.Scanner;

public class Assignment60 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of electric units consumed :");
		int units = sc.nextInt();
		if(units <= 100)
		{
			System.out.println("The electricity bill is :" + units*5);
		}
		else if (units >100)
		{
			System.out.println("The electricity bill is :" + units*10);
		}
		sc.close();
	}

}
