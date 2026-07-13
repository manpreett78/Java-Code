package practice;

public class StringProblem {
	public static void main(String[] args) {
		
		String a = "Automation";
		String b = "AutomationTesting";
		System.out.println(a.toLowerCase());
		System.out.println(a.toUpperCase());
		
		boolean b1 = a.equals(b);
		System.out.println(b1);
		
		boolean b2 = b.contains(a);
		System.out.println(b2);
		
		boolean b3 = a.equalsIgnoreCase("AUTOMATION");
		System.out.println(b3);
	}

}
