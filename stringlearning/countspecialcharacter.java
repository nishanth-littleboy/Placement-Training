package stringlearning;
public class countspecialchars {
    public static void main(String[] args) {
        String s = "Java21! @2026#";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                count++;
            }
        }

        System.out.println(count); // 3 (!, @, #)
    }
}