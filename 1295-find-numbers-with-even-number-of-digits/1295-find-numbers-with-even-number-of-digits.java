class Solution {
    public int findNumbers(int[] nums) {

        // edge Cases
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int number = 0;
        int digitCount = 0;
        int evenCount = 0;
        int index = 0;

        while (index < nums.length) {
            number = nums[index];

            // If number is Negative (edge Case)
            if (number < 0) {
                number = number * -1;
            }

            digitCount = 0;
            while (number != 0) {
                number = number / 10;
                digitCount = digitCount + 1;
            }

            // if Single Digit and value is 0; ( this case is handled in above while itself)
            // if(number == 0)
            // {
            //     digitCount = digitCount + 1;
            // }

            if (digitCount % 2 == 0) {
                evenCount = evenCount + 1;
            }

            index = index + 1;
        }

        return evenCount;
    }
}