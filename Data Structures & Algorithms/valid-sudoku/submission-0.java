class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> hs = new HashSet<>();

        for (int row = 0;row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                char val = board[row][col];

                if (val != '.') {

                    if (!hs.add(val+" found in row "+row) || !hs.add(val+" found in column "+col) || !hs.add(val+" found in  sub-box"+row/3+"-"+col/3)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
