package utils;

public class Utility5 {

    public static int countMaxOccurrences(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return 0;
        }
        
        int max = numbers[0];
        int count = 1;
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                count = 1;
            } else if (numbers[i] == max) {
                count++;
            }
        }
        
        return count;
    }
}
