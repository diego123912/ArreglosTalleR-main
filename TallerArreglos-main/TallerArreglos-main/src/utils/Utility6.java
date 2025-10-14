package utils;

public class Utility6 {
    public static boolean promedio(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        int average = sum / numbers.length;
        for (int num : numbers) {
            if (num == average) {
                return true;
            }
        }
        return false;
    }
}
