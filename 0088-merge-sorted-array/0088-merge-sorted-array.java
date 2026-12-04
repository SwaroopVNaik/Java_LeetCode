class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) 
    {
        if(nums1 == null || nums1.length == 0)
        {
            return;
        }

        if(nums2 == null || nums2.length == 0)
        {
            return;
        }

        int secondIndex = 0;
        int index = 0;
        while(index < nums1.length && secondIndex < nums2.length)
        {
            if(nums1[index] == 0)
            {
                nums1[index] = nums2[secondIndex ++];
                index = index + 1;
            }
            else
            {
                index = index + 1;
            }
        }
        
        for(int i = 0; i < nums1.length; i++)
        {
            for(int j = i + 1; j < nums1.length; j++)
            {
                // Swapping
                if(nums1[i] > nums1[j])
                {
                    int temp = nums1[i];
                    nums1[i] = nums1[j];
                    nums1[j] = temp;
                }
            }
        }
    }
}