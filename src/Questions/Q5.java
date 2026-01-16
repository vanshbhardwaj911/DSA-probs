package Questions;

public class Q5 {
    public static void main(String[] args) {
//        int[] array = {-2,1,-3,4,-1,2,1,-5,4};
        int[] array = {5, 4, -1, 7, 8};
        int sum = array[0];
        int current = array[0];

        for (int i = 1; i < array.length; i++) {
            current = Math.max(array[i], current + array[i]);
//            current = (current + array[i]) >= array[i] ? (current + array[i]) : array[i];
            sum = Math.max(current, sum);
        }

        System.out.println(sum);
        
        /*
        int i = 0;
        int sum = 0;
        int totalSum = 0;
        for(int j = 0 ; j < array.length ;j++){
            if (i == j){
                sum = array[i];
                continue;
            } else {
                for(int a = i ; a <= j ; a++){
                    totalSum = totalSum + array[a];
                }
            }
            if (totalSum > sum){
                i = i + 1;
                sum = totalSum;
                totalSum = 0;
            }
        }
        System.out.println(sum);
        */


    }
}
