package Questions;

public class Q2 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        int[] answer = new int[nums.length];
//        for(int i = 0 ; i < nums.length ;  i++){
//            int product = 1;
//            for (int j = 0 ; j < nums.length ; j ++){
//                if (j == i){
//                    continue;
//                }
//                else {
//                    product = product * nums[j];
//                    answer[i] = product;
//                }
//            }
//        }
//
//        for(int a : answer){
//            System.out.println(a);
//        }

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int leftP = 1;
        int rightP = 1;

        for (int i = 0 ; i < nums.length ; i++){
            left[i] = leftP;
            leftP = leftP * nums[i];
        }

        for (int i = nums.length - 1;i >= 0 ; i-- ){
            right[i] = rightP;
            rightP = rightP * nums[i];
        }

        for(int j = 0 ; j < nums.length ; j++){
            answer[j] = left[j] * right[j];
        }

        for (int point : answer){
            System.out.print(point+",");
        }
    }
}
