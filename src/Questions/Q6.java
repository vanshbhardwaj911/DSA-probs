package Questions;

public class Q6 {
    public static void main(String[] args) {
//        int[] array = {7,1,5,3,6,4};
        int[] array = {2,4,1};
        int small = 0;
        int max = array[0];

        for(int i = 0 ; i < array.length ; i++){
            if (array[i]< max){
                max = array[i];
            } else if ((array[i] - max) > small) {
                small= array[i] - max;
            }
        }

        System.out.println(small);

//        for(int i = 0 ; i  <array.length ; i++){
//            if (array[i] < array[small]){
//                small = i;
//                max = i;
//            }
//        }
//        for(int j = small ; j  < array.length ; j ++){
//            if (array[j] > array[max]){
//                max = j;
//            }
//        }
//        System.out.println(array[max] - array[small]);
    }
}
