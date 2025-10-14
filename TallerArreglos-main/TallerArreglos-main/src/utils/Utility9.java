package utils;

public class Utility9 {
    public static String showRange(int[] array) {
        if (array == null || array.length == 0) {
            return "Porfavor ingrese al menos un numero";
        }
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            result.append("Número ").append(num).append(": ");
            
            if (num <= 1) {
                result.append("No hay números entre 1 y ").append(num);
            } else {
                for (int j = 1; j <= num; j++) {
                    result.append(j);
                    if (j < num) {
                        result.append(", ");
                    }
                }
            }
            
            if (i < array.length - 1) {
                result.append("\n");
            }
        }
        
        return result.toString();
    }
}
