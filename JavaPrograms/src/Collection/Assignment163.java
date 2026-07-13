//Write a program to iterate each character present in the string
package Collection;

import java.util.Scanner;

public class Assignment163 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a String of your choice :");
		String s = sc.next();
		for (int i=0; i<=s.length()-1;i++)
		{
			System.out.println(s.charAt(i));
		}
		sc.close();
	}

}
