package stringlearning;

public class sort_marks_ascending {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		for (int i = 0; i < marks.length; i++) {
			for (int j = i + 1; j < marks.length; j++) {
				if (marks[i] > marks[j]) {
					int temp = marks[i];
					marks[i] = marks[j];
					marks[j] = temp;
				}
			}
		}
		for (int i = 0; i < marks.length; i++) {
			System.out.println(marks[i]);
		}
	}
}
