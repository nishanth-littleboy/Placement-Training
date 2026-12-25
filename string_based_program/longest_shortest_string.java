package stringlearning;

public class longest_shortest_string {
	public static void main(String[] args) {
		String arr[] = {"Java", "Python", "C", "Programming", "SQL"};
		String longest = arr[0];
		String shortest = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i].length() > longest.length()) {
				longest = arr[i];
			}
			if (arr[i].length() < shortest.length()) {
				shortest = arr[i];
			}
		}
		System.out.println("Longest: " + longest);
		System.out.println("Shortest: " + shortest);
	}
}
