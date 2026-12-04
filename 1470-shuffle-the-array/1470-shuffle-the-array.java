class Solution {
    public int[] shuffle(int[] nums, int n) {

        int leftIndex = 0;
        int rightIndex = n;
        int ansIndex = 0;

        int ans[] = new int[nums.length];

        while(leftIndex < n && rightIndex <= nums.length - 1 && ansIndex <= nums.length - 1)
        {
            ans[ansIndex] = nums[leftIndex];
            leftIndex = leftIndex + 1;
            ansIndex = ansIndex + 1;

            ans[ansIndex] = nums[rightIndex];
            rightIndex = rightIndex + 1;
            ansIndex = ansIndex + 1;
        }

        return ans;

    }
}