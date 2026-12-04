class Solution {
    public int[] twoSum(int[] nums, int target) {

        if(nums.length == 0)
        {
            System.out.println("Array is Empty");
            return new int[]{};
        }
        else
        {
            for(int prev = 0; prev < nums.length; prev = prev + 1)
            {
                for(int next = prev + 1; next < nums.length; next = next + 1)
                {
                    if((nums[prev] + nums[next]) == target)
                    {
                        return new int[]{prev, next};
                    }
                }

            }
        }

        return new int[]{};

    }
}