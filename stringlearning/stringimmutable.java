package stringlearning;

public class stringimmutable {

	public static void main(String[] args) {
		//String s="Programming";
		//s=s.concat("World");
		//System.out.println(s.length());
		//System.out.println(s.charAt(3));
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,7));
		//System.out.println(s.indexOf('g'));
		String s="java,python,c,sql";
		String arr[]=s.split(",");
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		//}
		String s="Hello";
		for(int i=0; i<s.length; i++) {
			System.out.print(s.charat(i)+ " ");
		}
				
	 }

}
