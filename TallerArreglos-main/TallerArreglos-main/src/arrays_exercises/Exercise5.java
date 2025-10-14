package arrays_exercises;

import javax.swing.*;
import utils.Utility5;

public class Exercise5 {
    public static void execute() {
        int[] numbers = new int[10];

        // Collect numbers from user
        for (int i = 0; i < numbers.length; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido");
                i--; // Retry this input
            }
        }

        // Count occurrences of the maximum number
        int maxCount = Utility5.countMaxOccurrences(numbers);
        
        // Find the maximum value to display in the result
        int maxValue = numbers.length > 0 ? numbers[0] : 0;
        for (int num : numbers) {
            if (num > maxValue) {
                maxValue = num;
            }
        }
        
        // Show result
        JOptionPane.showMessageDialog(null, 
            "El número mayor es: " + maxValue + 
            "\nSe repite " + maxCount + " vez/veces en el arreglo.");
    }
}
