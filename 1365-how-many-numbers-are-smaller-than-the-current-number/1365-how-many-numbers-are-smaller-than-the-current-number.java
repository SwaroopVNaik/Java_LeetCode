class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) 
    {
        if(nums == null || nums.length == 0)
        {
            return new int[]{0, 0};
        }

        int [] newArray = new int[nums.length];
        int newIndex = 0;
        int index = 0;
        int smallerNumberCounter = 0;

        while(index < nums.length)
        {
            int j = 0;
            while(j < nums.length)
            {
                if(nums[j] < nums[index])
                {
                    smallerNumberCounter++;
                }
                j = j + 1;
            }

            newArray[newIndex ++] = smallerNumberCounter;
                
            smallerNumberCounter = 0;
            
            index = index + 1;
        }


        return newArray;
    }
}