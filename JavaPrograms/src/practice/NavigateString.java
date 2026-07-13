package practice;

import java.util.Scanner;

public class NavigateString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string of your choice:");
		String s = sc.next();
		
		for (int i =0; i<s.length();i++)
		{
			System.out.println(s.charAt(i));
		}
		sc.close();
		
	}

}
