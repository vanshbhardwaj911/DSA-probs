package Questions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Q1 {
    public static void main(String[] args) {
        int[] nums = {2, 7, 5, 11, 15};
        int target = 9;

//        int left = 0;
//        int right = nums.length - 1;
//        while (right > left){
//            int sum = nums[left] + nums[right];
//            if (sum == target){
//                System.out.println(Arrays.toString(new int[]{left, right}));
//                break;
//            } else if (sum > target) {
//                right--;
//            }
//            else {
//                left++;
//            }
//        }

        Map<Integer,Integer> checkMap = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i ++){
            int needed = target - nums[i];
            checkMap.put(nums[i],i);
            if (checkMap.containsKey(needed)){
                System.out.println(checkMap.get(needed) + "," + i);
            }
        }

    }
}
