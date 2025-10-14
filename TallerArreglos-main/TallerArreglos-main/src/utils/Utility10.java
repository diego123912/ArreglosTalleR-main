package utils;

import javax.swing.*;
import model.Student;

public class Utility10 {
    
    public static Student readStudentData(int studentNumber) {
        String id = JOptionPane.showInputDialog("Estudiante " + studentNumber + "\nIngrese la cédula:");
        
        byte gender;
        do {
            String genderInput = JOptionPane.showInputDialog("Estudiante " + studentNumber + "\nIngrese el sexo (1-Masculino, 2-Femenino):");
            gender = Byte.parseByte(genderInput);
        } while (gender != 1 && gender != 2);
        
        double salary = Double.parseDouble(JOptionPane.showInputDialog("Estudiante " + studentNumber + "\nIngrese el sueldo:"));
        
        byte works;
        do {
            String worksInput = JOptionPane.showInputDialog("Estudiante " + studentNumber + "\n¿Trabaja? (1-Sí, 2-No):");
            works = Byte.parseByte(worksInput);
        } while (works != 1 && works != 2);
        
        return new Student(id, gender, salary, works == 1);
    }
    
    public static String generateStatistics(Student[] surveys) {
        int totalStudents = surveys.length;
        int maleCount = 0;
        int femaleCount = 0;
        int workingMales = 0;
        int workingFemales = 0;
        double maleSalarySum = 0;
        double femaleSalarySum = 0;
        
        for (Student student : surveys) {
            if (student.getGender() == 1) {
                maleCount++;
                if (student.isWork()) {
                    workingMales++;
                    maleSalarySum += student.getSalary();
                }
            } else {
                femaleCount++;
                if (student.isWork()) {
                    workingFemales++;
                    femaleSalarySum += student.getSalary();
                }
            }
        }
        
        // Calculate percentages
        double malePercentage = (double) maleCount / totalStudents * 100;
        double femalePercentage = (double) femaleCount / totalStudents * 100;
        
        double workingMalesPercentage = maleCount > 0 ? (double) workingMales / maleCount * 100 : 0;
        double workingFemalesPercentage = femaleCount > 0 ? (double) workingFemales / femaleCount * 100 : 0;
        
        double avgMaleSalary = workingMales > 0 ? maleSalarySum / workingMales : 0;
        double avgFemaleSalary = workingFemales > 0 ? femaleSalarySum / workingFemales : 0;
        
        return "Estadísticas de la encuesta:\n" +
               "--------------------------------\n" +
               String.format("Porcentaje de hombres: %.2f%%\n", malePercentage) +
               String.format("Porcentaje de mujeres: %.2f%%\n", femalePercentage) +
               String.format("\nHombres que trabajan: %.2f%%\n", workingMalesPercentage) +
               String.format("Sueldo promedio de hombres que trabajan: $%,.2f\n", avgMaleSalary) +
               String.format("\nMujeres que trabajan: %.2f%%\n", workingFemalesPercentage) +
               String.format("Sueldo promedio de mujeres que trabajan: $%,.2f", avgFemaleSalary);
    }
}
