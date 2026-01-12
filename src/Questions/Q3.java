package Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Q3 {
    public static void main(String[] args) {
        int[] list1 = {1, 2};
        int[] list2 = {3, 4};

        List<Integer> list = Stream.concat(Arrays.stream(list1).boxed(), Arrays.stream(list2).boxed()).sorted().toList();
        System.out.println(list);

        int length = list.size();
        if(length % 2 != 0){
            float answer = list.get((length - 1)/2);
            System.out.println(answer);
        }
        else {
            int left = list.get(((length)/2) - 1);
            int right = list.get((length) /2);
            float answer = (float) (left + right) /2;
            System.out.println(answer);
        }

    }
}
