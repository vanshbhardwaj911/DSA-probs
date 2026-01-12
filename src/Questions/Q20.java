package Questions;

import java.util.*;
import java.util.stream.Collectors;

public class Q20 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 2, 1, 2, 3, 1, 3, 2};
//        int[] nums = {1,2,1,2,1,2,3,1,3,2};

        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int e : nums) {
            map.put(e, map.getOrDefault(e, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());

        entries.sort((a, b) -> b.getValue() - a.getValue());

        int k = 2;
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = entries.get(i).getKey();
        }

        System.out.println(Arrays.toString(result));

//        int[] array = Arrays.stream(nums)
//                .boxed()
//                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
//                .entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
//                .limit(2)
//                .mapToInt(Map.Entry::getKey)
//                .toArray();

//        System.out.println(list);

    }
}
