package practice;

public class EvenNos {
	public static void main(String[] args) {
		for (int i=1; i<=200; i++)
		{
			if (i%2!=0)
			{
				continue;
			}
			else
			{
				System.out.println("Number is even number :" + i);
			}
		}
	}

}
