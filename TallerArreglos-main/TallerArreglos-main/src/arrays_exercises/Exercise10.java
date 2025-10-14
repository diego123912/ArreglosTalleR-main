package arrays_exercises;

import model.Student;
import utils.Utility10;
import javax.swing.*;

public class Exercise10 {

    public static void execute() {
        int n;
        do {
            String input = JOptionPane.showInputDialog("Ingrese el número de estudiantes (máximo 50):");
            n = Integer.parseInt(input);
        } while (n <= 0 || n > 50);

        Student[] surveys = new Student[n];
        fillSurveys(surveys);
        showStatistics(surveys);
    }

    public static void fillSurveys(Student[] surveys) {
        for (int i = 0; i < surveys.length; i++) {
            surveys[i] = Utility10.readStudentData(i + 1);
        }
    }
    
    public static void showStatistics(Student[] surveys) {
        String results = Utility10.generateStatistics(surveys);
        JOptionPane.showMessageDialog(null, results, "Resultados de la Encuesta", JOptionPane.INFORMATION_MESSAGE);
    }
}
