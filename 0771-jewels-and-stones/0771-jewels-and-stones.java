class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        
        HashSet <Character> jewel = new HashSet<>(); 
        for(int index = 0; index < jewels.length(); index++)
        {
            char ch = jewels.charAt(index);

            jewel.add(ch);
        }

        int count = 0;

        for(int index = 0; index < stones.length(); index++)
        {
            char ch = stones.charAt(index);

            if(jewel.contains(ch))
            {
                count++;
            }
        }

        return count;

    }
}