class Solution {
    public String reverseWords(String s) 
    {
        String result = ""; 
        String temp = "";

        for(int index = 0; index < s.length(); index = index + 1)
        {
            if(s.charAt(index) != ' ')
            {
                temp = s.charAt(index) + temp;
            }
            else
            {
                result = result + temp + ' ';
                temp = "";
            }
        }

        result += temp;

        return result;
    }  
}