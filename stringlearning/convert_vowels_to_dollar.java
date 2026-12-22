package stringlearning;

public class convert_vowels_to_dollar {

	public static void main(String[] args) {
		String s = "hello";
		String result = s.replaceAll("[aeiouAEIOU]", "\\$");
		System.out.println(result);
	}

}