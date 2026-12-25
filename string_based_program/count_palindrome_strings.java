package stringlearning;

public class count_palindrome_strings {
	public static void main(String[] args) {
		String arr[] = {"madam", "hello", "level", "java", "radar", "racecar"};
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			String rev = "";
			for (int j = arr[i].length() - 1; j >= 0; j--) {
				rev = rev + arr[i].charAt(j);
			}
			if (arr[i].equals(rev)) {
				count++;
			}
		}
		System.out.println("Count: " + count);
	}
}
