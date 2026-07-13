//Write a program to demonstrate the following functions like append, insert, replace, delete, reverse, capacity, charAt, length, substring(int) & substring (start & end index) using StringBuffer concept
package Collection;

public class Assignment169 {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Automation");
		sb.append(" Testing");
		System.out.println(sb);
		sb.append(" Hello how are you, hope you are fine here");
		System.out.println(sb);
		sb.insert(0, false);
		System.out.println(sb);
		sb.insert(10, "$");
		System.out.println(sb);
		sb.replace(10, 15, "XXXXX");
		System.out.println(sb);
		sb.delete(0, 4);
	    System.out.println(sb);
	    sb.reverse();
	    System.out.println(sb);
		System.out.println(sb.capacity());
		//sb.charAt(15);
		System.out.println(sb.charAt(10));
		System.out.println(sb.length());
		String a = sb.substring(10);
		System.out.println(a);
		System.out.println(sb.substring(0, 6));
		
		
		
		
	}

}
