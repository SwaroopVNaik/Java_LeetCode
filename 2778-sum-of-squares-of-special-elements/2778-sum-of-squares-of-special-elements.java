class Solution {
    public int sumOfSquares(int[] nums) 
    {
        if(nums == null || nums.length == 0)
        {
            return 0;
        }

        int countElements = 0;
        int numbers = 0;
        int squareNumbers = 0;

        for(int index = 1; index <= nums.length; index = index + 1)
        {
            countElements = countElements + 1;
        }

        for(int index = 1; index <= nums.length; index = index + 1)
        {
            if(countElements % index == 0)
            {
                squareNumbers = squareNumbers + (nums[index - 1] * nums[index - 1]);
            }
        }

        return squareNumbers;    
    }
}