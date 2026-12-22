package stringlearning;

import java.util.*;

public class palidrome_not {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String: ");
		String s = sc.nextLine();

		String reversed = new StringBuilder(s).reverse().toString();

		if (s.equalsIgnoreCase(reversed)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a Palindrome");
		}
	}

}