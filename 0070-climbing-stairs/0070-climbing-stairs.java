class Solution {
    public int climbStairs(int n) {
        
        int [] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        int result = climbStairsV1(n, memo);

        return result;

    }

    public int climbStairsV1(int n, int [] memo)
    {
        if(n <= 1)
        {
            return 1;
        }

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int stepOne = climbStairsV1(n - 1, memo);
        int stepTwo = climbStairsV1(n - 2, memo);

        int possibleWay = stepOne + stepTwo;
        memo[n] = possibleWay;

        return possibleWay;
    }
}