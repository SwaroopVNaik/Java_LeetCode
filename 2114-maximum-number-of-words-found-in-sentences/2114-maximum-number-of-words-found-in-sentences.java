class Solution {
    public int mostWordsFound(String[] sentences) 
    {
        int maxWords = 0;

        for(int index = 0; index < sentences.length; index = index + 1) 
        {
            int words = 1;
            for(int j = 0; j < sentences[index].length(); j = j + 1)
            {
                if(sentences[index].charAt(j) == ' ')
                {
                    words = words + 1;
                }
            }

            if(words > maxWords)
            {
                maxWords = words;
            }
        }

        return maxWords;  
    }
}