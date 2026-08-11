package string;

import java.util.*;

public class GroupAnagrams {
    static void main() {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs) {
            // 1. Convert to char array
            char[] chars = str.toCharArray();

            // 2. Sort the array
            Arrays.sort(chars);

            // 3. Convert back to String
            String sorted = new String(chars);
            if(!map.containsKey(sorted)) {
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(sorted, list);
            }
            else {
                map.get(sorted).add(str);
            }



        }

        map.entrySet().stream().map(e -> e.getValue()).forEach(System.out::print);

    }


}
