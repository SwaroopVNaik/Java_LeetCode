class Solution {
    public int[][] transpose(int[][] matrix) 
    {
        int [][] newArray = new int[matrix[0].length][matrix.length];

        for(int row = 0; row < matrix.length; row = row + 1)
        {
            for(int col = 0; col < matrix[row].length; col = col + 1)
            {
                newArray[col][row] = matrix[row][col];
            }
        }

        return newArray;    
    }
}