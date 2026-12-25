package stringlearning;

public class find_duplicate_strings {
	public static void main(String[] args) {
		String arr[] = {"java", "python", "java", "c", "python", "sql","c"};
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					System.out.println("Duplicate: " + arr[i]);
					break;
				}
			}
		}
	}
}
