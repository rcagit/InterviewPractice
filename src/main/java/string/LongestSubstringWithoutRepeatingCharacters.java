package string;

public class LongestSubstringWithoutRepeatingCharacters {
    static void main() {
        String s = "abcabcbb";
        int n = s.length();
        int ans = 0;
        int start = 0;
        int[] index = new int[128]; // current index of character
        // try to extend the range [i, j]
        for (int j = 0, i = 0; j < n; j++) {
            i = Math.max(index[s.charAt(j)], i);
            int currentLength = j - i + 1;
            if (currentLength > ans) {
                ans = currentLength;
                start = i;
            }
            index[s.charAt(j)] = j + 1;
        }
        System.out.println("Substring: " + s.substring(start, start + ans));
        System.out.println("Length: " + ans);
    }
}
