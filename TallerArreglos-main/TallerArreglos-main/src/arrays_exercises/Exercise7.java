package arrays_exercises;

import utils.Utility7;
import javax.swing.*;

public class Exercise7 {
    public static void execute() {
        int[] numbers = new int[10];

        // Read numbers from user
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero " + (i + 1) + ":"));
        }

        int position = Utility7.findPositionOfMaxDigitSum(numbers);
        
        if (position != -1) {
            int number = numbers[position];
            int digitSum = Utility7.digitSum(number);
            String message = String.format(
                "El número con la mayor suma de dígitos es %d en la posición %d.\n" +
                "Suma de dígitos: %d", 
                number, position + 1, digitSum);
            JOptionPane.showMessageDialog(null, message);
        } else {
            JOptionPane.showMessageDialog(null, "No se ingresaron números válidos.");
        }
    }
}
