package stringlearning;

public class search_string {
	public static void main(String[] args) {
		String arr[] = {"java", "python", "c", "sql"};
		String target = "python";
		boolean found = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].equals(target)) {
				found = true;
				break;
			}
		}
		if (found) {
			System.out.println("Found");
		} else {
			System.out.println("Not Found");
		}
	}
}
