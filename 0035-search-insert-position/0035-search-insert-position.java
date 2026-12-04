class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length == 0)
        {
            System.out.println("Array is Empty");
            return 0;
        }
        for(int index = 0; index < nums.length; index = index + 1)
        {
            if(target == nums[index])
            {
                return index;
            }
            else if(target != nums[index])
            {
                if(target < nums[index])
                {
                    return index;
                }
            }
        }

        return nums.length;

    }
}