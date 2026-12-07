class Solution {
    public boolean checkValid(int[][] matrix) {

        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            boolean[] rowCheck = new boolean[n];
            for (int j = 0; j < n; j++) {
                int num = matrix[i][j] - 1;
                if (rowCheck[num]) {
                    return false; 
                }
                rowCheck[num] = true;
            }
        }

        
        for (int j = 0; j < n; j++) {
            boolean[] colCheck = new boolean[n];
            for (int i = 0; i < n; i++) {
                int num = matrix[i][j] - 1;
                if (colCheck[num]) {
                    return false;
                }
                colCheck[num] = true;
            }
        }

       
        return true;
    }
}
    