package arrays_exercises;

import utils.Utility2;

import javax.swing.*;

public class Exercise2 {
    public static void execute() {
        int[] numbers = new int[10];
        int positionMax = -1;

        for (int i = 0; i < 10; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número" + " " + (i + 1) + ":");
            numbers[i] = Integer.parseInt(input);
        }
        positionMax = Utility2.findPositionPrimeNumber(numbers);

        if (positionMax != -1) {
            JOptionPane.showMessageDialog(null,
                    "El número primo más grande es " + numbers[positionMax] + 
                    " y se encuentra en la posición " + (positionMax + 1));
        } else {
            JOptionPane.showMessageDialog(null,
                    "No se encontraron números primos");
        }

    }
}

