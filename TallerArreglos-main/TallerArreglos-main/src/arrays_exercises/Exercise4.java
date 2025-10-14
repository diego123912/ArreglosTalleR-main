package arrays_exercises;

import utils.Utility4;

import javax.swing.*;
public class Exercise4 {
    public static void execute() {
        int[] numbers = new int[10];
        StringBuilder result = new StringBuilder("Números que terminan en 4:\n\n");
        boolean found = false;
        
        // Leer los 10 números
        for (int i = 0; i < 10; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un NUMERO");
                i--; //Vuelve a pedir que ingrese el numero
                continue;
            }
        }
        
        // Buscar números que terminan en 4
        for (int i = 0; i < numbers.length; i++) {
            if (Utility4.endsFour(numbers[i])) {
                result.append("• Número: ").append(numbers[i])
                     .append(" en la posición ").append(i + 1).append("\n");
                found = true;
            }
        }
        
        if (!found) {
            result.append("No se encontraron números que terminen en 4");
        }
        
        JOptionPane.showMessageDialog(null, result.toString(), 
            "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
