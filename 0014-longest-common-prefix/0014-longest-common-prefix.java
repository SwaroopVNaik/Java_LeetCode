class Solution {
    public String longestCommonPrefix(String[] strs) 
    {
        StringBuilder builder = new StringBuilder();
        Arrays.sort(strs);

        String wordOne = strs[0];
        String wordTwo = strs[strs.length - 1];

        int index = 0;
        while(index < wordOne.length())
        {
            if(wordOne.charAt(index) == wordTwo.charAt(index))
            {
                builder.append(wordOne.charAt(index));
                index = index + 1;
            }
            else
            {
                break;
            }
        }

        return builder.toString();

    }
}