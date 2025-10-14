package utils;

import javax.swing.*;

public class Utility4 {
    public static boolean endsFour(int number) {
        // Get the last digit by taking modulo 10
        int lastDigit = Math.abs(number) % 10;
        return lastDigit == 4;
    }

    public static int[] readIntegerArray(String message, int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            String input = JOptionPane.showInputDialog(message + " " + (i + 1) + ":");
            try {
                array[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Por favor ingrese un número válido");

                i--; // Retry this index
            }
        }
        return array;
    }
}
