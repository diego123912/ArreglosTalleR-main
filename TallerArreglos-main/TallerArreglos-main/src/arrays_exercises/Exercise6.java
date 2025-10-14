
package arrays_exercises;

import javax.swing.*;
import utils.Utility6;

public class Exercise6 {
    public static void execute() {
        int[] numbers = new int[10];
        int sum = 0;

        // Read numbers from user
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero " + (i + 1) + ":"));
            sum += numbers[i];
        }

        // Calculate integer average
        int average = sum / numbers.length;

        // Check if average exists in the array
        boolean found = false;
        for (int num : numbers) {
            if (num == average) {
                found = true;
                break;
            }
        }
        
        // Show result
        String message = "El promedio entero es: " + average + "\n";
        message += found 
            ? "El promedio SÍ se encuentra en el arreglo."
            : "El promedio NO se encuentra en el arreglo.";
            
        JOptionPane.showMessageDialog(null, message);
    }
}