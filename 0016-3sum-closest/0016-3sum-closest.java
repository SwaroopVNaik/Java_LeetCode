class Solution {
    public int threeSumClosest(int[] nums, int target) 
    {

        Arrays.sort(nums);

        int sum = 0;
        int closest = nums[0] + nums[1] + nums[2];

        outer :
        for(int i = 0; i < nums.length; i = i + 1)
        {
            int j = i + 1;
            int k = nums.length - 1;

            while(j < k)
            {
                sum = nums[i] + nums[j] + nums[k];

                if(Math.abs(sum - target) < Math.abs(closest - target))
                {
                    closest = sum;   
                }

                if(sum < target)
                {
                    j = j + 1;
                }
                else
                {
                    k = k - 1;
                }
            }
        }

        return closest;
    }
}