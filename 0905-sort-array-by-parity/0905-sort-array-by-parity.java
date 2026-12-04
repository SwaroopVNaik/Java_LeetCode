class Solution {
    public int[] sortArrayByParity(int[] nums) {

        // Edge case
        if(nums == null || nums.length == 0)
        {
            return new int[]{-1};
        }

        int rightIndex = 0;
        int leftIndex = 0;
        int temp = 0;

        // Logic
        while(rightIndex < nums.length && leftIndex < nums.length)
        {
            if(nums[rightIndex] % 2 == 0)
            {

                temp = nums[leftIndex];
                nums[leftIndex] = nums[rightIndex];
                nums[rightIndex] = temp;
                leftIndex++;
            }

            rightIndex++;
        }

        return nums;

    }
}