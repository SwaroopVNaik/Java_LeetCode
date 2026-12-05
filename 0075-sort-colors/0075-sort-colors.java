class Solution {
    public void sortColors(int[] nums) 
    {
        for(int i = 0; i < nums.length; i = i + 1)
        {
            int index = 0;
            int lastIndex = nums.length - 1;

            while(index < lastIndex)
            {
                if(nums[index] > nums[index + 1])
                {
                    int temp = nums[index + 1];
                    nums[index + 1] =  nums[index];
                    nums[index] = temp;

                    index = index + 1;
                }
                else if(nums[index] > nums[lastIndex])
                {
                    int temp = nums[index];
                    nums[index] = nums[lastIndex];
                    nums[lastIndex] = temp;

                    lastIndex = lastIndex - 1;
                }
                else
                {
                    index = index + 1;
                }
            }
        }
    }
}