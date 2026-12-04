class Solution {
    public int strStr(String haystack, String needle) 
    {
        return haystack.indexOf(needle);

        // SubString Approch

        // int result = 0;
        // int index = 0;
        // int secondIndex = 0;

        // StringBuilder sb = new StringBuilder();

        // int length = needle.length();

        // while(index < length && index < haystack.length())
        // {
        //     sb.append(haystack.charAt(index));

        //     index = index + 1;
        // }

        // String newString = sb.toString();

        // return newString.indexOf(needle);

    }
}