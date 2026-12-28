class Solution {
    public String mergeAlternately(String word1, String word2) 
    {
        StringBuilder result = new StringBuilder();

        int right = 0;
        int left  = 0;

        while(right < word1.length() || left < word2.length())
        {
            if(right < word1.length())
            {
                result.append(word1.charAt(right));
            }

            if(left < word2.length())
            {
                result.append(word2.charAt(left));
            }

            right++;
            left++;
        }

        return result.toString();
    }
}