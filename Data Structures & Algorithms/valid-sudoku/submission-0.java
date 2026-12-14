class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                char value = board[row][col];

                if (value == '.') {
                    continue;
                }

                // Check row
                if (!rows[row].add(value)) {
                    return false;
                }

                // Check column
                if (!cols[col].add(value)) {
                    return false;
                }

                // Find 3x3 box
                int boxIndex =
                    (row / 3) * 3 + (col / 3);

                // Check box
                if (!boxes[boxIndex].add(value)) {
                    return false;
                }
            }
        }

        return true;
    }
}