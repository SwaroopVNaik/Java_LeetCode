class Solution {
    public int getLucky(String s, int k) 
    {
        StringBuilder result = new StringBuilder();
        int total = 0;

        for(int index = 0; index < s.length(); index = index + 1)
        {
            char letter = s.charAt(index);
            int position = (letter - 'a') + 1;

            result.append(position);
        }

        for(int index = 0; index < result.length(); index = index + 1)
        {
            total = total + result.charAt(index) - '0';
        }

        int number = total;
        int totalV1 = 0;

        while(k > 1)
        {
            totalV1 = 0;
            while(number > 0)
            {
                int digits = number % 10;
                totalV1 = totalV1 + digits;
                number = number / 10;
            }
            
            number = totalV1;
            total = totalV1;

            k = k - 1;
        }

        return total;
    }
}