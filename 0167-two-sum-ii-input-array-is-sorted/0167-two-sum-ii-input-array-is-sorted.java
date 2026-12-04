class Solution {
    public int[] twoSum(int[] numbers, int target) 
    {
        int index = 0;
        int lastIndex = numbers.length - 1;

        while(index < lastIndex)
        {
            int result = numbers[index] + numbers[lastIndex];

            if(result == target)
            {
                break;
            }

            if(result > target)
            {
                lastIndex = lastIndex - 1;
            }
            else if(result < target)
            {
                index = index + 1;
            }
        }

        return new int[]{index + 1, lastIndex + 1};  
    }
}