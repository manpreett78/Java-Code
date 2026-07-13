//Write a program to demonstrate the following functions like append, insert, replace, delete, reverse, capacity, charAt, length, substring(int) & substring (start & end index) using StringBuilder concept
package Collection;

public class Assignment170 {
	public static void main(String[] args) {
		StringBuilder s1 = new StringBuilder("Manpreet Singh Talwar");
		s1.append(false);
		System.out.println(s1);
		s1.insert(3, '#');
		System.out.println(s1);
		s1.replace(0, 4, "Man");
		System.out.println(s1);
		s1.delete(21, 26);
		System.out.println(s1);
		System.out.println(s1.reverse());
		System.out.println(s1.capacity());
		System.out.println(s1.charAt(2));
		System.out.println(s1.length());
		System.out.println(s1.substring(3));
		System.out.println(s1.substring(2, 6));
		
	}

}
