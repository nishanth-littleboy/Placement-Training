package stringlearning;
import java.util.*;
import java.util.regex.*;
public class anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		Arrays.sort(a);  //elinst
		Arrays.sort(b);  //elintst
		Arrays.equals(a,b);
		if(Arrays.equals(a,b)) {
			System.out.println("Anagrm");
		}else {
			System.out.println("Not Anagram");
		}
	}

}
