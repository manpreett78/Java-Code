//Write a program where input is "Manish Kumar Tiwari" and output is 
//M
//K
//T
//using either string builder or string buffer
package Collection;

public class Assignment159 {
	    public static void main(String[] args) {

	        StringBuilder sb = new StringBuilder("Manish Kumar tiwari");

	        // Print first character
	        System.out.println(Character.toUpperCase(sb.charAt(0)));

	        // Find spaces and print next character
	        for (int i = 0; i < sb.length(); i++) {
	            if (sb.charAt(i) == ' ') {
	                System.out.println(Character.toUpperCase(sb.charAt(i + 1)));
	            }
	        }
	    }
	}

