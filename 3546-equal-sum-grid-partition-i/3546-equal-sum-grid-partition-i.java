class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        long  sum = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                sum += grid[i][j];
            }
        }
        if (sum % 2 != 0)
            return false;
        sum = sum / 2;
        // horizontal
        long local = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                local += grid[i][j];

            }

            if (local == sum)
                return true;
        }
        // vertical
        local = 0;
        for (int i = 0; i < grid[0].length; i++) {
            for (int j = 0; j < grid.length; j++) {
                local += grid[j][i];

            }
            if (local == sum)
                return true;
        }

        return false;
    }
}