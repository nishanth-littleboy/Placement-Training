package stringlearning;

public class second_highest_mark {
	public static void main(String[] args) {
		int marks[] = {78, 45, 92, 30, 65, 88};
		int highest = marks[0];
		int second = marks[0];
		for (int i = 1; i < marks.length; i++) {
			if (marks[i] > highest) {
				second = highest;
				highest = marks[i];
			} else if (marks[i] > second && marks[i] != highest) {
				second = marks[i];
			}
		}
		System.out.println("Second Highest: " + second);
	}
}
