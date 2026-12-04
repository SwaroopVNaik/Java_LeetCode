class Solution {
    public int search(int[] nums, int target) {

        // TestCases
        if(nums == null || nums.length == 0)
        {
            return -1;
        }

        int leftIndex = 0;
        int rightIndex = nums.length - 1;
        int midIndex = 0;


        while(leftIndex <= rightIndex)
        {
            // Main Logic
            midIndex = leftIndex + (rightIndex - leftIndex) / 2;

            if(target == nums[midIndex])
            {
                return midIndex;
            }
            else if(target > nums[midIndex])
            {
                leftIndex = midIndex + 1;
            }
            else if(target < nums[midIndex])
            {
                rightIndex = midIndex - 1;
            }
        }

        return -1;

    }
}