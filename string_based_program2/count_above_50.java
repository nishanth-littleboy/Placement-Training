package stringlearning;

public class count_above_50 {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		int count = 0;
		for (int i = 0; i < marks.length; i++) {
			if (marks[i] > 50) {
				count++;
			}
		}
		System.out.println("Count above 50: " + count);
	}
}
