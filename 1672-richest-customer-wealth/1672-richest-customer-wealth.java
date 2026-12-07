class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        int sum = 0;
        int large = 0;

        for(int row = 0; row < accounts.length; row = row + 1)
        {
            int col = 0;
            for(col = 0; col < accounts[row].length; col = col + 1)
            {
                sum = sum + accounts[row][col];
            }

            if(sum > large)
            {
                large = sum;
            }

            sum = 0;
        }

        return large;
    }
}