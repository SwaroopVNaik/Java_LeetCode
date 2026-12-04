class Solution {
    public int removeDuplicates(int[] nums) 
    {
        if(nums == null || nums.length == 0)
        {
            return 0;
        }

        if(nums.length == 1)
        {
            return 1;
        }

        int index = 0;
        int jndex = 0;
        while(index < nums.length && jndex < nums.length)
        {
            if(nums[index] == nums[jndex])
            {
                jndex = jndex + 1;
            }
            else
            {
                index = index + 1;
                nums[index] = nums[jndex];
            }
        }

        return index + 1;
    }
}