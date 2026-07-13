package module1;

import java.util.Scanner;

public class Assignment131 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string of your choice");
		String s = sc.next();
		System.out.println("The entered String is :" + s);
		String str ="";
		for (int i=s.length()-1;i>=0;i--)
		{
			char c = s.charAt(i);
			str = str+c;
		}
		System.out.println("The reversed string is " + str);
		if(s.equalsIgnoreCase(str))
		{
			System.out.println("String is a Palindrome");
		}
		else
		{
			System.out.println("String is not a Palindrome");
		}
		sc.close();
	}
	

}
