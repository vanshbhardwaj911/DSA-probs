package Questions;

import java.util.HashMap;
import java.util.Map;

public class Q11 {
    public static void main(String[] args) {
        String word = "pwwkew";
        int count = 0;
        int max = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (char s : word.toCharArray()) {
            if (map.containsKey(s)) {
                max = Math.max(max, count);
                count = 0;
            } else {
                map.put(s, 1);
                count++;
            }
        }
        System.out.println(max);
    }
}
