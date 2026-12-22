package stringlearning;

import java.util.regex.*;

public class regualr_expression {

	public static void main(String[] args) {
		String s = "Hello123";
		Pattern p = Pattern.compile("[//w]+"); // search pannra pattern stores pandrathu
		Matcher m = p.matcher(s); // compare panni papom 
		if (m.find()) {
			System.out.println("Number Found: " + m.group()); //enna match agutho athellam match pandrathu
		}
	}

}