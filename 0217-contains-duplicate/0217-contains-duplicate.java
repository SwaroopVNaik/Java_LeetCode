class Solution {
    public boolean containsDuplicate(int[] nums) 
    {
        boolean result = false;

        // outer:
        // for(int index = 0; index < nums.length; index = index + 1)
        // {
        //     for(int lastIndex = index + 1; lastIndex < nums.length; lastIndex = lastIndex + 1)
        //     {
        //         if(nums[index] == nums[lastIndex])
        //         {
        //             result = true;
        //             break outer;
        //         }
        //     }   

        // }

        HashSet <Integer> map = new HashSet<>();

        for(int index = 0; index < nums.length; index = index + 1)
        {
            if(map.contains(nums[index]))
            {
                result = true;
                break;
            }
            else
            {
                map.add(nums[index]);
            }
        }

        return result;
    }
}