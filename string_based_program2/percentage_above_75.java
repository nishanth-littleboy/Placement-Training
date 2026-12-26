package stringlearning;

public class percentage_above_75 {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		int count = 0;
		for (int i = 0; i < marks.length; i++) {
			if (marks[i] > 75) {
				count++;
			}
		}
		double percentage = ((double) count / marks.length) * 100;
		System.out.println("Percentage above 75: " + percentage + "%");
	}
}
