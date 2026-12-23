package stringlearning;
public class countdigits {
    public static void main(String[] args) {
        String s = "Java21! 2026";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                count++;
            }
        }

        System.out.println(count); // 6
    }
}