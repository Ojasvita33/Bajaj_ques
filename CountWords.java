public class CountWords {
    public static int countWords(String s) {
        if (s == null || s.isEmpty()) return 0;
        String[] words = s.trim().split("\\s+");
        return s.trim().isEmpty() ? 0 : words.length;
    }
    public static void main(String[] args) {
        String input = "Hello World! This is a test.";
        System.out.println(countWords(input));
    }
}

