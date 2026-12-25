package stringlearning;

public class count_ending_char {
	public static void main(String[] args) {
		String arr[] = {"java", "python", "scala", "c", "ada"};
		char target = 'a';
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].charAt(arr[i].length() - 1) == target) {
				count++;
			}
		}
		System.out.println("Count: " + count);
	}
}
