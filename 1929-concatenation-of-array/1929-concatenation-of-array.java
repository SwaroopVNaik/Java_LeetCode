class Solution {
    public int[] getConcatenation(int[] nums) {

        int ans [] = new int[nums.length * 2];

        // Copying the elements of nums1 to ans 
        for(int index = 0; index <= nums.length - 1; index = index + 1)
        {
            ans[index] = nums[index];
            ans[nums.length + index] = nums[index];
        }

            return ans;

    }
}