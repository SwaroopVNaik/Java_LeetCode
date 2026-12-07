class Solution {
    public int countNegatives(int[][] grid) 
    {
        int count = 0;
        for(int row = 0; row < grid.length; row = row + 1)
        {
            for(int col = 0; col < grid[row].length; col = col + 1)
            {
                if(grid[row][col] < 0)
                {
                    count = count + 1;
                }
            }
        }

        return count;
    }
}