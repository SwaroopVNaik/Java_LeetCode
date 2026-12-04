class Solution {
    public int lengthOfLastWord(String s) 
    {
        if(s.length() == 0)
        {
            return 0;
        }

        if(s == null)
        {
            return 0;
        }

        int counter = 0;

        int index = s.length() - 1;

        // ingnoring trailing spaces
        while(index >= 0 && s.charAt(index) == ' ')
        {
            index--;
        } 

        // count last word

        while(index >= 0 && s.charAt(index) != ' ')
        {
            counter = counter + 1;

            index--;
        }

        return counter;
    }
}