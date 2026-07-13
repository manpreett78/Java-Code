package practice;

public class STB {
	public static void main(String[] args) {
		StringBuffer s1 = new StringBuffer();
		System.out.println(s1.capacity());
		s1.ensureCapacity(20);
		System.out.println(s1.capacity());
		System.out.println(s1.append("My school name is Euro"));
		System.out.println(s1.capacity());
	}

}
