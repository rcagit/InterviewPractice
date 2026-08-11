package string;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "abcdabcbb";
        String longest = "";
        String current = "";

        for (char c : s.toCharArray()) {
            if (current.contains(String.valueOf(c))) {
                // Cut the duplicate and everything before it
                current = current.substring(current.indexOf(c) + 1);
            }
            current += c; // Add new character

            if (current.length() > longest.length()) {
                longest = current;
            }
        }

        System.out.println("Substring: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
