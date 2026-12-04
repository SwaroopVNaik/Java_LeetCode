class Solution {
    public int[] plusOne(int[] digits) {
        
        if(digits == null || digits.length == 0)
        {
            return new int[]{0, 0};
        }

        // int digitCounter = 0;
        // int index = digits.length - 1;

        // while (index >= 0) 
        // {
        //     if (digits[index] == 9)
        //     {
        //         {
        //             digitCounter = digitCounter + 1;
        //         }
        //     }

        //     digitCounter = digitCounter + 1;
        //     index = index - 1;
        // }

        // int newArray[] = new int[digitCounter];
        // int newIndex = newArray.length - 1;
        // int number = 0;

        // index = digits.length - 1;

        // while (index >= 0) 
        // {
        //     if (index < digits.length - 1 && index >= 0) 
        //     {
        //         number = digits[index];
                
        //         if (number >= 9) 
        //         {
        //             number = number + 1;

        //             while (number > 0) 
        //             {
        //                 int lastDigit = number % 10;
        //                 newArray[newIndex--] = lastDigit;
        //                 number = number / 10;
        //             }

        //             index = index - 1;
        //         }
        //         else
        //         {
        //             newArray[newIndex--] = digits[index--];
        //         }

        //     } 
        //     else if (index == digits.length - 1) 
        //     {
        //         number = digits[index];

        //         if (number >= 9) 
        //         {
        //             number = number + 1;

        //             while (number > 0) 
        //             {
        //                 int lastDigit = number % 10;
        //                 newArray[newIndex--] = lastDigit;
        //                 number = number / 10;
        //             }

        //             index = index - 1;
        //         } 
        //         else 
        //         {
        //             newArray[newIndex--] = digits[index--] + 1;
        //         }
        //     }
        // }

        // return newArray;

        int index = digits.length - 1;
        while(index >= 0)
        {
            if(digits[index] == 9)
            {
                digits[index] = 0;
            }
            else 
            {
                digits[index]++;
                return digits;
            }

            index = index - 1;
        }

        int [] newArray = new int[digits.length + 1];

        newArray[0] = 1;

        return newArray;
    }
}