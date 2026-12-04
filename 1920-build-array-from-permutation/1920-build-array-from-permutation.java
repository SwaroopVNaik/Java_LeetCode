class Solution {
    public int[] buildArray(int[] nums) { 

        if(nums == null || nums.length == 0)
        {
            return new int[]{0, 0};
        }

        int [] newArray = new int[nums.length];
        int newIndex = 0;

        int index = 0;
        while(index < nums.length)
        {
            newArray[newIndex ++] = nums[nums[index]];

            index = index + 1;
        }

        return newArray;
    }
}