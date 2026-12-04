class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        if(nums == null || nums.length == 0)
        {
            return -1;
        }

        int consecutiveOne = 0;
        int numberCounter = 0; 
        int index = 0;
        int result = 0;

        while(index < nums.length)
        {
            if(nums[index] == 1)
            {
                consecutiveOne = consecutiveOne + 1; // 1 ,2,3, 4
            } 
            else if(nums[index] == 0 || nums[index] < 0)
            {
                if(consecutiveOne > numberCounter)
                {
                    numberCounter = consecutiveOne;
                }

                consecutiveOne = 0;
            }

            index = index + 1;
        }

        if(consecutiveOne > numberCounter)
        {
            result = consecutiveOne;
        }
        else if(consecutiveOne < numberCounter)
        {
            result = numberCounter;
        }
        else if(consecutiveOne == numberCounter)
        {
            result = consecutiveOne;
        }

        return result;
    }
}