class Solution {
    public boolean isHappy(int n)
    {
        if(n == 1)
        {
            return true;
        }
        else if(n == 0)
        {
            return false;
        }

        HashSet <Integer> num = new HashSet<>();

        boolean result = true;
        int total = 0;

        int number = n;

        while(number != 1)
        {
            if(num.contains(number))
            {
                result = false;
                break;
            }
            else
            {
                num.add(number);
            }

            total = 0;

            while(number > 0)
            {
                int digit = number % 10;

                int squareNum = digit * digit;

                total = total + squareNum;

                number = number / 10;
            }

            number = total;

        }

        if(total == 1)
        {
            result = true;
        }
        else
        {
            result = false;
        }

        return result;
        
    }
}