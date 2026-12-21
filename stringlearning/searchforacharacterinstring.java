package stringlearning;

public class searchforacharacterinstring {

	public static void main(String[] args) {
		String s="Hello";
		char ch='s';
		boolean found=false;
		for(int i=0; i<s.length(); i++) {
			if(s.charAt(i)==ch) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("Found");
		}else {
			System.out.println("Not Found");
		}
	}

}
