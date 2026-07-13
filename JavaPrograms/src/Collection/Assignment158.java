//Write a program where Input is"Manish Kumar Tiwari" and Output is "MKT"
package Collection;

public class Assignment158 {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Manish Kumar Tiwari");
		
		StringBuffer result = new StringBuffer();
		
		result.append(sb.charAt(0));
		
		for (int i=0; i<sb.length();i++)
		{
			if (sb.charAt(i) ==' ')
			{
				result.append(sb.charAt(i + 1));
			}
		}
		System.out.println(result);
	}

}
