package string;

import java.util.*;

public class LongestSubstringWithoutRepeatingCharactersBackup {
    static void main() {
        String s = "abcabcbb";
        Map<String,Integer> map = new HashMap<>();
        Set<Character> chars = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for(char c: s.toCharArray()) {
            if(chars.contains(c)) {
                map.put(sb.toString(), sb.length());
                sb = new StringBuilder();
                chars = new HashSet<>();
            }
            sb.append(c);
            chars.add(c);

        }

        System.out.println(map);

        Map.Entry<String, Integer> highestEntry = Collections.max(
                map.entrySet(),
                Map.Entry.comparingByValue()
        );

        // 2. Extract both pieces from the entry
        String key = highestEntry.getKey();
        int value = highestEntry.getValue();
        System.out.println(key+ " "+value);
    }
}
