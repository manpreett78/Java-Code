//Write a program with different string buffer functions 
package Collection;

public class Assignment164 {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Automation Testing");
		StringBuffer sb1 = new StringBuffer("Automation Testing1");
		System.out.println(sb);
		System.out.println(sb1);
		System.out.println(sb.compareTo(sb1)); // Compare two String buffer for equility, if not equal displays -1 else displays 0
		System.out.println(sb.codePointAt(3)); // Will display the ASCII equivalent of the charcter at a specified index in String buffer
	}

}
