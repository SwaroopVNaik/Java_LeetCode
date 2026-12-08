class Solution {
    public void setZeroes(int[][] matrix) 
    {
        boolean [] rowStatus = new boolean[matrix.length];
        boolean [] colStatus = new boolean[matrix[0].length];

        for(int row = 0; row < matrix.length; row = row + 1)
        {
            for(int col = 0; col < matrix[row].length; col = col + 1)
            {
                if(matrix[row][col] == 0)
                {
                    rowStatus[row] = true;
                    colStatus[col] = true; 
                }
            }
        }

        for(int row = 0; row < matrix.length; row = row + 1)
        {
            for(int col = 0; col < matrix[row].length; col = col + 1)
            {
                if(rowStatus[row] == true || colStatus[col] == true)
                {
                    matrix[row][col] = 0;
                }
            }
        }


    }
}