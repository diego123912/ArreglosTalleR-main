package utils;

public class Utility7 {
    public static int digitSum(int number) {
        int sum = 0;
        number = Math.abs(number); // Handle negative numbers
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
    
    public static int findPositionOfMaxDigitSum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }
        
        int maxSum = -1;
        int position = -1;
        
        for (int i = 0; i < numbers.length; i++) {
            int currentSum = digitSum(numbers[i]);
            if (currentSum > maxSum) {
                maxSum = currentSum;
                position = i;
            }
        }
        
        return position;
    }
}
