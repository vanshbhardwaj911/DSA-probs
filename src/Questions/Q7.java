package Questions;

public class Q7 {
    public static void main(String[] args) {
//        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int[] height = {4,2,0,3,2,5};
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        int leftMaxPoint = height[0];
        int rightMaxPoint = height[height.length - 1];
        int[] finalLevel = new int[height.length];

        for(int i = 0 ; i < height.length ; i++){
            leftMaxPoint = Math.max(leftMaxPoint, height[i]);
            leftMax[i] = leftMaxPoint;
        }

        for(int i = height.length - 1 ;i >= 0 ;i--){
            rightMaxPoint = Math.max(rightMaxPoint, height[i]);
            rightMax[i] = rightMaxPoint;
        }

        for (int i =0 ;i < finalLevel.length ; i ++){
            int min = (Math.min(leftMax[i], rightMax[i])) - height[i];
            finalLevel[i] = Math.max(min,0);
        }

        int sum = 0;
        for (int i = 0 ; i < finalLevel.length ; i++){
            sum = sum + finalLevel[i];
        }
        System.out.println(sum);
    }
}
