public class T79 {
    public static void main(String[] args) {

    }
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfs(char[][] board, String word, int i, int j, int index) {
        if (index == word.length()) {
            return true;
        }
        //如果不满足此条件中任意一个直接return false
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != word.charAt(index)) {
            return false;
        }
        //和图论那一章一样，进行递归时为了防止死循环，先将本身改掉
        board[i][j] = ' ';
        //递归，向4个方向进行dfs
        boolean res = dfs(board, word, i + 1, j, index + 1) || dfs(board, word, i - 1, j, index + 1) || dfs(board, word, i, j + 1, index + 1) || dfs(board, word, i, j - 1, index + 1);
        //递归完了之后再把本身改回来
        board[i][j] = word.charAt(index);
        return res;
    }
}
