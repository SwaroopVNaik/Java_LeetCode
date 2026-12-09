class Solution {
    public int missingNumber(int[] nums) {

        Arrays.sort(nums);

        int count = 0;

        for(int index = 0; index < nums.length; index = index + 1)
        {
            if(count != nums[index])
            {
                break;
            }

            count = count + 1;
        }

        return count;
    }
}