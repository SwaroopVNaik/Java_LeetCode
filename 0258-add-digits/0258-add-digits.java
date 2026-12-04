class Solution {
    public int addDigits(int num) 
    {
        int total = 0;
        int totalV = 0;

        while(num > 0)
        {
            int digits = num % 10;

            total = total + digits;

            num = num / 10;
        }

        while(total > 9)
        {
            totalV = 0;

            while(total > 0)
            {
                int digits = total % 10;

                totalV = totalV + digits;

                total = total / 10;
            }

            total = totalV;

        }

        return total;
    }
}