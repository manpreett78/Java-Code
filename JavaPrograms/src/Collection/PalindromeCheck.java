package Collection;

import java.util.Scanner;

public class PalindromeCheck {
	public static void main(String[] args) {
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the string which needs to be checked whethet it is Palindrome or not");
		String s = s1.next();
		System.out.println("Entered String is " + s);
		
		String str="";
		
				for (int i=0; i<s.length();i++)
				{
					char c = s.charAt(i);
					str = c+str;
				}
				System.out.println("The reversed string is " + str);
				if (s.equalsIgnoreCase(str))
				{
					System.out.println("Entered String is a Palindrome");
				}
				else
				{
					System.out.println("Entered String is not a Palindrome");
				}
				s1.close();
	}
	
	

}
