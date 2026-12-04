class Solution {
    public int removeElement(int[] nums, int val) 
    {

        if(nums == null || nums.length == 0)
        {
            return 0;
        }

        if(nums.length == 1)
        {
            if(nums[0] == val)
            {
                return 0;
            }
        }

        int index = 0;
        int jindex = nums.length - 1;

        while(index < jindex)
        {
            if(nums[jindex] == val)
            {
                jindex = jindex - 1;
            }

            if(nums[index] == val)
            {
                int temp = nums[index];
                nums[index] = nums[jindex];
                nums[jindex] = temp;

                jindex = jindex - 1;
            }
            else
            {
                index = index + 1;
            }
        }

        int k = 0;
        index = 0;
        while(index < nums.length)
        {
            if(nums[index] != val)
            {
                k = k + 1;
            }

            index = index + 1;
        }

        return k;
    }
}