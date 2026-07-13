//Write a program using different methods in string buffer
package Collection;

public class Assignment161 {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Automation testing");
		System.out.println(sb);
		sb.append(sb);
		System.out.println(sb);
		System.out.println(sb.hashCode());
		System.out.println(sb.substring(18, 36));
		sb.replace(18, 36, "");
		System.out.println(sb);
	}

}
