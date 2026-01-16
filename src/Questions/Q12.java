package Questions;

import java.util.Arrays;

public class Q12 {
    public static void main(String[] args) {
        String[] strs = {"flower", "flow", "flight"};
//        String[] strs = {"dog", "racecar", "car"};

        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[strs.length - 1];

        int s = 0;

        for (int i = 0; i < strs[0].length(); i++) {
            if (first.charAt(i) == last.charAt(i)) {
                s++;
            } else {
                break;
            }
        }

        System.out.println(first.substring(0, s));
    }
}
