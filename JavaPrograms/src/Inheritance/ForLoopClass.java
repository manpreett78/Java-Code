package Inheritance;

public class ForLoopClass {
	public static void main(String[] args) throws InterruptedException {
		for(int i=0;i<100;i++)
		{
			System.out.println(i);
			Thread.sleep(2000);
		}
		System.out.println("End of for loop");
	}

}
