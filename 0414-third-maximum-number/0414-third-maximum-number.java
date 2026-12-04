class Solution {
    public int thirdMax(int[] nums) 
    {
        long firstLargest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;
        long thirdLargest = Long.MIN_VALUE;
        
        int index = 0;
        while(index < nums.length)
        {
            if(nums[index] > firstLargest)
            {
                thirdLargest = secondLargest;
                secondLargest = firstLargest;
                firstLargest = nums[index];
            }
            else if(nums[index] > secondLargest && nums[index] < firstLargest)
            {
                thirdLargest = secondLargest;
                secondLargest = nums[index];
            }
            else if(nums[index] > thirdLargest && nums[index] < secondLargest)
            {
                thirdLargest = nums[index];
            }

            index = index + 1;
        }

        if(thirdLargest == Long.MIN_VALUE)
        {
            return (int)firstLargest;
        }

        return (int)thirdLargest;
    }
}