package arrays_exercises;
import utils.Utility1;

import javax.swing.*;

public class Exercise1 {
    public static void execute() {
        int[] numbers = new int[10];
        boolean error;

        for (int i = 0; i < 10; i++) {
            error = false;
            
            while (!error) {
                try {
                    String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");

                    
                    // Intentar convertir a número
                    numbers[i] = Integer.parseInt(input);
                    error = true;
                    
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                        "porfavor lea bien, ingresar un NUMERO");
                }
            }
        }

        // Mostrar el resultado solo si se ingresaron todos los números correctamente
        JOptionPane.showMessageDialog(null, Utility1.showArrayInteger(numbers));
    }
}
