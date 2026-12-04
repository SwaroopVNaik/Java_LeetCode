class Solution {
    public boolean isPalindrome(String s) 
    {
        String result = "";

        for(int index = 0; index < s.length(); index = index + 1)
        {
            if(s.charAt(index) >= 'A' && s.charAt(index) <= 'Z')
            {
                result += (char) (s.charAt(index) + 32);
            }
            else if(s.charAt(index) >= 'a' && s.charAt(index) <= 'z')
            {
                result += s.charAt(index);
            }
            else if(s.charAt(index) >= '0' && s.charAt(index) <= '9')
            {
                result += s.charAt(index);
            }
            else if(!((s.charAt(index) == ' ') ||
                   (s.charAt(index) >= '0' && s.charAt(index) <= '9') ||
                   (s.charAt(index) >= 'A' && s.charAt(index) <= 'Z') ||
                   (s.charAt(index) >= 'a' && s.charAt(index) <= 'z')))
                   {
                        continue;
                   }
        }

        int firstIndex = 0;
        int lastIndex = result.length() - 1;

        Boolean isPalindrome = true;

        while(firstIndex < lastIndex)
        {
            if(result.charAt(firstIndex) != result.charAt(lastIndex))
            {
                isPalindrome = false;
                break;
            }

            firstIndex++;
            lastIndex--;
        }

        return isPalindrome;
        
    }
}