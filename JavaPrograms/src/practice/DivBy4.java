package practice;

public class DivBy4 {
	public static void main(String[] args) {
		for (int i=1; i<=200; i++)
		{
			if (i%4!=0)
			{
				continue;
			}
			else
			{
				System.out.println("number is divisible by 4:" +i);
			}
		}
	}

}
