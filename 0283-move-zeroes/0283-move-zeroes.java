class Solution {
    public void moveZeroes(int[] nums) 
    {
        // if(nums == null || nums.length == 0)
        // {
        //     return;
        // }

        // if(nums.length == 1)
        // {
        //     return;
        // }

        // int index = 0;
        // int lastIndex = 0;

        // while(index < nums.length && lastIndex < nums.length)
        // {
        //     if(nums[index] == 0 && nums[lastIndex] != 0)
        //     {
        //         int temp = nums[index];
        //         nums[index] = nums[lastIndex];
        //         nums[lastIndex] = temp;

        //         index = index + 1;
        //     } 

        //     if(nums[index] == 0 && nums[lastIndex] == 0)
        //     {
        //         lastIndex = lastIndex + 1;
        //     }

        //     if(nums[index] != 0 && nums[lastIndex] != 0)
        //     {
        //         lastIndex = lastIndex + 1;
        //     }
        // }

        int index = 0;

        int j = 0;
        while(j < nums.length)
        {
            if(nums[j] != 0)
            {
                int temp = nums[j];
                nums[j] = nums[index];
                nums[index] = temp;

                index = index + 1;

            }

            j = j + 1;
        }
    }
}