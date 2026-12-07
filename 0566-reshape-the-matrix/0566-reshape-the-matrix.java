class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) 
    {
        int totalelements = 0;

        int [][] newMatrix = new int[r][c];

        for(int row = 0; row < mat.length; row = row + 1)
        {
            for(int col = 0; col < mat[row].length; col = col + 1)
            {
                totalelements = totalelements + 1;
            }
        }

        int requiredTotalelements = r * c;

        if(totalelements != requiredTotalelements)
        {
            return mat;
        }
        else
        {
            int counter = 0;
            for(int row = 0; row < mat.length; row = row + 1)
            {
                for(int col = 0; col < mat[row].length; col = col + 1)
                {
                    int newRow = counter / c;

                    int newCol = counter % c;

                    newMatrix[newRow][newCol] = mat[row][col];

                    counter = counter + 1;

                }
            }
        }

        return newMatrix;
    }
}