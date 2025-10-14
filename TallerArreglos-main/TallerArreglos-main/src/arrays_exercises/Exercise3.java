package arrays_exercises;

import utils.Utility3;

import javax.swing.*;
public class Exercise3 {

    public static void execute() {
        int[] numbersPrime = new int[10];
        int counter = 0;

        //recorre el arreglo
        for (int i = 100; i<=300 && counter < 10; i++){
        if (Utility3.isPrime(i)){
            numbersPrime[counter] = i;
            counter++;

        }

        }

        JOptionPane.showMessageDialog(null,
                "Los 10 numeors primos entre 100 y 300 son: ");
        for (int i = 0; i < 10; i++) {
            JOptionPane.showMessageDialog(null, numbersPrime[i]);
        }

    }
}
