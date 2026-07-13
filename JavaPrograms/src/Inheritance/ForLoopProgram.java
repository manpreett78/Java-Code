package Inheritance;

import java.net.MalformedURLException;
import java.net.URL;

public class ForLoopProgram {
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		URL u1 = new URL("https://www.google.com");
		for(int i =0; i<100;i++)
		{
			System.out.println(i);
			Thread.sleep(1000);
		}
		System.out.println("End of for loop");
	}

}
