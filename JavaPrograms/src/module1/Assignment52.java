//Write a program to check wheteher a character is a vowel or consonant must use if else block and scanner class
package module1;

import java.util.Scanner;

public class Assignment52 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a character of your choice :");
		char c = sc.next().charAt(0);
		c = Character.toUpperCase(c);
		if (c == 'A' || c == 'E' || c == 'I' || c =='O' || c=='U')
{
	System.out.println("The entered character is a Vowel :" +c);
}
		else
		{
			System.out.println("The entered character is consonant :" +c);
		}
		sc.close();
	}

}
