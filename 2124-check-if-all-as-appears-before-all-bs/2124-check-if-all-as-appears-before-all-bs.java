class Solution {
    public boolean checkString(String s) 
    {
        boolean result = true;
        int i = 0; 
        int j = 1;

        while(i < s.length() && j < s.length())
        {
            if(s.charAt(i) == 'a' && s.charAt(j) == 'a')
            {
                i++;
                j++;
            }
            else if(s.charAt(i) == 'a' && s.charAt(j) == 'b')
            {
                i++;
                j++;
            }
            else if(s.charAt(i) == 'b' && s.charAt(j) == 'b')
            {
                i++;
                j++;
            }
            else if(s.charAt(i) == 'b' && s.charAt(j) == 'a')
            {
                result = false;
                break;
            }

        }

        return result;
    }
}