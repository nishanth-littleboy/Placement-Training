package stringlearning;

public class count_starting_vowels {
	public static void main(String[] args) {
		String arr[] = {"Apple", "Banana", "Orange", "Mango", "Umbrella", "cat","Ice"};
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			char ch = arr[i].charAt(0);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
					|| ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
				count++;
			}
		}
		System.out.println("Count: " + count);
	}
}
