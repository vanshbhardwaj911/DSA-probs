package Questions;

public class Q13 {
    public static void main(String[] args) {
        String word = "vansh";
        int n = word.length();
        String emptyStr = "";
        for (int i = 0; i < n; i++) {
            int left = i;
            int right = i;
            while (left >= 0 && right < n && word.charAt(left) == word.charAt(right)) {
                left--;
                right++;
            }
            String temp = word.substring(left + 1, right);
            if (emptyStr.length() < temp.length()) {
                emptyStr = temp;
            }

            left = i;
            right = i + 1;
            while (left >= 0 && right < n && word.charAt(left) == word.charAt(right)) {
                left--;
                right++;
            }
            temp = word.substring(left + 1, right);
            if (emptyStr.length() < temp.length()) {
                emptyStr = temp;
            }
        }
        System.out.println(emptyStr);
    }
}
