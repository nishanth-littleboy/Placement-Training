package stringlearning;

public class string_builder {

	public static void main(String[] args) {
		//StringBuilder sb = new StringBuilder("Hello");
		//sb.append("World");
		//System.out.println(sb);
		StringBuffer sb=new StringBuffer("Java");
		sb.append("Programming");
		sb.insert(4, "Language");
		System.out.println(sb);
	}

}