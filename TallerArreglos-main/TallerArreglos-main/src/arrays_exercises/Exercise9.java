package arrays_exercises;

import utils.Utility9;
import javax.swing.*;

public class Exercise9 {
    public static void execute() {
        int[] numbers = new int[10];

        // Read numbers from user
        for (int i = 0; i < numbers.length; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el numero " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
                i--; // Retry this input
                continue;
            }
        }

        // Get the formatted result from Utility9
        String result = Utility9.showRange(numbers);
        
        // Display the result in a scrollable text area for better readability
        JTextArea textArea = new JTextArea(result, 15, 30);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(null, scrollPane, "Números del 1 a cada número ingresado", 
                                    JOptionPane.INFORMATION_MESSAGE);
    }
}
