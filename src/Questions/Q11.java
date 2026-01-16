package Questions;

import java.util.HashSet;
import java.util.Set;

public class Q11 {
    public static void main(String[] args) {
        String word = "";
        int count = 0;
        int maxCount = 0;

        Set<Character> set = new HashSet<>();

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            while (set.contains(c)) {
                set.remove(word.charAt(count));
                count++;
            }
            set.add(c);
            maxCount = Math.max(maxCount, i - count + 1);
        }
        System.out.println(maxCount);

//        String word = "abcabcbb";
//        int count = 0;
//        int max = 0;
//        Map<Character, Integer> map = new HashMap<>();
//
//        for (char s : word.toCharArray()) {
//            if (map.containsKey(s)) {
//                max = Math.max(max, count);
//                count = 0;
//            } else {
//                map.put(s, 1);
//                count++;
//            }
//        }
//        System.out.println(max);
    }
}
