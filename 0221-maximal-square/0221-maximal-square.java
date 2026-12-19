class Solution {
    public int maximalSquare(char[][] matrix) {
        int ans = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (i >= 1 && j >= 1 && matrix[i][j] >='1') {
                    if (matrix[i - 1][j] >= '1' && matrix[i - 1][j - 1] >= '1')if (matrix[i][j - 1] >= '1') {
                        matrix[i][j] += Math.min(matrix[i - 1][j]-'0', Math.min(matrix[i - 1][j - 1]-'0', matrix[i][j - 1]-'0'));
                    }
                }

                ans=Math.max(ans,matrix[i][j]-'0');
            }
        }
        // for (int i = 0; i < matrix.length; i++) {
        //     for (int j = 0; j < matrix[0].length; j++) {
        //         ans = Math.max(ans, matrix[i][j]);
        //     }
        // }
        return ans * ans;
    }
}