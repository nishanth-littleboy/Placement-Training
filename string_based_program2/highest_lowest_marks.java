package stringlearning;

public class highest_lowest_marks {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		int highest = marks[0];
		int lowest = marks[0];
		for (int i = 1; i < marks.length; i++) {
			if (marks[i] > highest) {
				highest = marks[i];
			}
			if (marks[i] < lowest) {
				lowest = marks[i];
			}
		}
		System.out.println("Highest: " + highest);
		System.out.println("Lowest: " + lowest);
	}
}
