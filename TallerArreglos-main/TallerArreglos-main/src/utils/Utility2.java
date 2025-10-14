package utils;

import javax.swing.*;

public class Utility2 {
    public static boolean showArrayInteger(int number){
        if (number <= 1){
            return false;
        }
        if (number == 2){
            return true;
        }
        if (number % 2 == 0){
            return false;
        }
        for (int i = 3; i <= Math.sqrt(number); i += 2){
            if (number % i == 0){
                return false;
            }
        }
        return true;
    }
    public static int findPositionPrimeNumber(int[] array){
        int positionMax = -1;
        int maxPrime = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (showArrayInteger(array[i]) && array[i] > maxPrime) {
                maxPrime = array[i];
                positionMax = i;
            }
        }

        return positionMax;
    }
}
