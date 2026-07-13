package Inheritance;

import java.util.Arrays;

public class ArraysAverage3 {
	public static void main(String[] args) {
		try
		{
			int [] input = new int[2];
			input[0] = 96;
			input[1] = 86;
			input[2] = 100;
			input[3] = 90;
			System.out.println(Arrays.toString(input));
		}
		catch(ArrayIndexOutOfBoundsException a1)
		{
			System.out.println("Please check your Array size");
		}
	}

}
