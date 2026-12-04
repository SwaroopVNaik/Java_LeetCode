class Solution {
    public boolean isAnagram(String s, String t) 
    {
        boolean result = true;

        if(s.length() != t.length())
        {
            return false;
        }
        else
        {
            int [] frequency = new int[65536];
            // int newIndex = 0;

            for(int index = 0; index < t.length(); index = index + 1)
            {
                frequency[t.charAt(index)]++;  
                frequency[s.charAt(index)]--;
            }

            for(int j : frequency)
            {
                if(j != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        return result;
    }
}