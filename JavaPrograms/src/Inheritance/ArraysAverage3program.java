package Inheritance;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ArraysAverage3program {
	public static void main(String[] args) {
		try
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Please enter the size of the array :");
			int [] input = new int[sc.nextInt()];
			input[0] = 86;
			input[1] = 96;
			input[2] = 100;
			input[3] = 90;
			System.out.println(Arrays.toString(input));
		}
		catch(ArrayIndexOutOfBoundsException a1)
		{
			System.out.println("Please check your array size:");
		}
		catch(NegativeArraySizeException a2)
		{
			System.out.println("Please make sure that the size of your array should not be a negative number");
		}
		catch(InputMismatchException a3)
		{
			System.out.println("Please make sure the size of your array should only be a number");
		} 
		
	}
	

}
