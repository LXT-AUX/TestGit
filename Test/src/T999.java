public class T999 {
    public static void main(String[] args) {

    }
    public static int numRookCaptures(char[][] board) {
        int res = 0;
        //遍历棋盘寻找R
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == 'R') {
                    //向左寻找
                    for (int k = j - 1; k >= 0; k--) {
                        if (board[i][k] == 'B') {
                            break;
                        }else if (board[i][k] == 'p') {
                            res++;
                            break;
                        }
                    }
                    //向右寻找
                    for (int k = j + 1; k < 8; k++) {
                        if (board[i][k] == 'B') {
                            break;
                        }else if (board[i][k] == 'p') {
                            res++;
                            break;
                        }
                    }
                    //向上寻找
                    for (int k = i - 1; k >= 0; k--) {
                        if (board[k][j] == 'B') {
                            break;
                        }else if (board[k][j] == 'p') {
                            res++;
                            break;
                        }
                    }
                    //向下寻找
                    for (int k = i + 1; k < 8; k++) {
                        if (board[k][j] == 'B') {
                            break;
                        }else if (board[k][j] == 'p') {
                            res++;
                            break;
                        }
                    }
                }
            }
        }
        return res;
    }
}
