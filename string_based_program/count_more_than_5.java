package stringlearning;

public class count_more_than_5 {
	public static void main(String[] args) {
		String arr[] = {"Java", "Python", "Hello", "Programming", "World", "Spring"};
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].length() > 5) {
				count++;
			}
		}
		System.out.println("Count: " + count);
	}
}
