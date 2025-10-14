package utils;

import javax.swing.*;

public class Utility1 {
    public static String showArrayInteger(int[] array) {
        if (array == null || array.length == 0) {
            return "Por favor ingrese al menos un número";
        }

        try {
            int max = array[0];
            int position = 0;

            // Encontrar el número mayor y su posición
            for (int i = 0; i < array.length; i++) {
                if (array[i] > max) {
                    max = array[i];
                    position = i;
                }
            }

            // Construir el resultado
            StringBuilder resultado = new StringBuilder("Números ingresados:\n");
            for (int i = 0; i < array.length; i++) {
                resultado.append("Posición ").append(i + 1).append(": ").append(array[i]);
                if (i == position) {
                    resultado.append(" (Mayor)");
                }
                resultado.append("\n");
            }
            
            resultado.append("\nEl número mayor es: ")
                    .append(max)
                    .append(" y se encuentra en la posición ")
                    .append(position + 1);

            return resultado.toString();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error: Se ha ingresado un valor no numérico.\n" +
                "Por favor ingrese solo números enteros.",
                "Error de entrada",
                JOptionPane.ERROR_MESSAGE);
            return "Por favor ingrese solo números enteros.";

        }
    }
}