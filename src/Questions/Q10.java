package Questions;

public class Q10 {
    public static void main(String[] args) {
        char[][] board = {new char[]{'A', 'B', 'C', 'E'},
                new char[]{'S', 'F', 'C', 'S'},
                new char[]{'A', 'D', 'E', 'E'}};

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 'D') {
                    System.out.println(i + "," + j);
                }
            }
        }

//        System.out.println(Arrays.deepToString(board));
    }
}
