class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Set<String> hset = new HashSet<>();

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {

                if (board[row][col] == '.') {
                    continue;
                }

                if (!hset.add(board[row][col] + " found in row "+row) || !hset.add(board[row][col] + " found in column "+col) || !hset.add(board[row][col] + " found in sub-box "+row/3+", "+col/3)) {
                    return false;
                }
            }
        }

        return true;
    }
}
