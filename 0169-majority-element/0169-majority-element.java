class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int num : nums)
        {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int value = 0;
        for(Map.Entry<Integer, Integer> element : map.entrySet())
        {
            if(element.getValue() > nums.length / 2)
            {
                value = element.getKey();
            }
        }

        return value;
    }
}