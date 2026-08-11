package string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CompressString {
    static void main() {
        String[] chars = {"a","a","b","b","c","c","c"};

        Map<String, Integer> map = new HashMap<>();
        for(String str : chars) {
            if(map.containsKey(str)) {
                int count = map.get(str);
                count += 1;
                map.put(str,count);

            }else {
                map.put(str,1);
            }
        }
        List<String> list = new ArrayList<>();
        for(Map.Entry entry : map.entrySet()) {
            list.add(String.valueOf(entry.getKey()));
            list.add(String.valueOf(entry.getValue()));
        }
        System.out.println(list.stream().map(e-> "\""+e+"\"").toList());
            }
}
