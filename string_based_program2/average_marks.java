package stringlearning;

public class average_marks {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		int sum = 0;
		for (int i = 0; i < marks.length; i++) {
			sum = sum + marks[i];
		}
		double avg = (double) sum / marks.length;
		System.out.println("Average: " + avg);
	}
}
