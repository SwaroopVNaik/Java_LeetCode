class Solution {
    public void reverseString(char[] s) {
        
        if(s == null || s.length == 0)
        {
            return;
        }

        int indexFirst = 0;
        int indexLast = s.length - 1;
        char temp = ' ';

        while(indexFirst < s.length && indexLast >= 0)
        {
            if(indexFirst < indexLast)
            {
                temp = s[indexFirst];
                s[indexFirst] = s[indexLast];
                s[indexLast] = temp;
            }

            indexFirst = indexFirst + 1;
            indexLast = indexLast - 1;
        }

    }
}