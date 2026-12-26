package stringlearning;

public class count_failed {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 22};
		int count = 0;
		for (int i = 0; i < marks.length; i++) {
			if (marks[i] < 35) {
				count++;
			}
		}
		System.out.println("Failed count: " + count);
	}
}
