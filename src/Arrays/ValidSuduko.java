package Arrays;

public class ValidSuduko {
    public static boolean isValidSudoku(char[][] board) {
        // check rows and columns
        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[9];
            boolean[] col = new boolean[9];

            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int num = board[i][j] - '1';
                    if(row[num]) {
                        return false;
                    }
                    row[num] = true;
                }

                if (board[j][i] != '.') {
                    int num = board[j][i] - '1';
                    if(col[num]) {
                        return false;
                    }
                    col[num] = true;
                }
            }
        }

        // 3 * 3 matrix checking
        for(int row = 0; row < 9; row += 3){
            for (int col = 0; col < 9; col += 3) {
                boolean[] box = new boolean[9];

                for(int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        if (board[i][j] != '.') {
                            int num = board[i][j] - '1';
                            if(box[num]) {
                                return false;
                            }
                            box[num] = true;
                        }
                    }
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        char[][] board = new char[][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
        boolean ans = isValidSudoku(board);
        System.out.println(ans);
    }
}
