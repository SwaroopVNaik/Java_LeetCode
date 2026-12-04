class Solution {
    public int diagonalSum(int[][] mat) 
    {
        int row = 0;
        int col = 0;
        int sum = 0;
        int collength = mat.length;
        int number = 0;

        if(mat.length == 1)
        {
            return mat[row][col];
        }

        for(row = 0; row < mat.length; row = row + 1)
        {
            for(col = 0; col < mat.length; col = col + 1)
            {
                if(row == col)
                {
                    sum = sum + mat[row][col];
                }
                else if(row + col == collength - 1)
                {
                    sum = sum + mat[row][col];
                }
            }
        }

        return sum;
    }
}