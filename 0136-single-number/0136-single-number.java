class Solution {
    public int singleNumber(int[] nums) 
    {
        if(nums.length == 1)
        {
            return nums[0];
        }

        int result = 0;

        for(int index = 0; index < nums.length; index = index + 1)
        {
            result = result ^ nums[index];
        }

        return result;
    }
}