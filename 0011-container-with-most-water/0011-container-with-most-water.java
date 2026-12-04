class Solution {
    public int maxArea(int[] height) 
    {
        int index = 0;
        int lastIndex = height.length - 1;
        int water = 0;
        int area = 0;

        while(index < lastIndex)
        {
            // Area = height * width
            area = Math.min(height[index], height[lastIndex]) * (lastIndex - index);

            water = Math.max(area, water);

            if(height[index] < height[lastIndex])
            {
                index = index + 1;
            }
            else
            {
                lastIndex = lastIndex - 1;
            }

        }

        return water;
    }
}