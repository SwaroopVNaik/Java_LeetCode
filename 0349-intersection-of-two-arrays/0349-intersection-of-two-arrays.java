class Solution {
    public int[] intersection(int[] nums1, int[] nums2) 
    {
        HashSet <Integer> map = new HashSet<>();

        for(int index = 0; index < nums1.length; index = index + 1)
        {
            map.add(nums1[index]);
        }

        ArrayList <Integer> array = new ArrayList<>();

        for(int i = 0; i < nums2.length; i = i + 1)
        {
            if((map.contains(nums2[i])) && (!array.contains(nums2[i])))
            {
                array.add(nums2[i]);
            }
        }

        int [] result = new int[array.size()];

        for(int j = 0; j < array.size(); j = j + 1)
        {
            result[j] = array.get(j);
        }

        return result;
    }
}