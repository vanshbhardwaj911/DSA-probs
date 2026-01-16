package Questions;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 5;
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i++) {
            int next = a + b;
            System.out.println(a);
            a = b;
            b = next;
        }
    }
}
