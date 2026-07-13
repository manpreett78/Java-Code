package practice;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String of your choice");
		String s = sc.next();
		String rev="";
		
		for(int i = s.length()-1; i>=0; i--)
		{
			char c1 = s.charAt(i);
			rev = rev +c1;
		}
		System.out.println(rev);
		sc.close();
	}

}
