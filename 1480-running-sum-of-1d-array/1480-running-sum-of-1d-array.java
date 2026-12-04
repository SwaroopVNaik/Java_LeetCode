class Solution {
    public int[] runningSum(int[] nums) 
    {
        if(nums == null || nums.length == 0)
        {
            return new int[]{0, 0};
        }

        int sumIndex = 0;

        int index = 1;
        while(index < nums.length)
        {

            nums[index] = nums[index - 1] + nums[index];
            

            index = index + 1;
            
        }

        return nums;

    }
}