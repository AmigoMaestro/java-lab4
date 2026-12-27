package ru.trukhin.model;

// задача 2.1.9 + 3.1.4: студент, реализующий Сравнимое
public class Student implements Sravnimoe<Student> {
    private String name;
    private int[] grades;

    // конструктор: проверяем каждую оценку
    public Student(String name, int[] grades) {
        this.name = name;
        if (grades == null) {
            this.grades = new int[0];
        } else {
            for (int i = 0; i < grades.length; i++) {
                if (grades[i] < 2 || grades[i] > 5) {
                    throw new IllegalArgumentException("Оценка должна быть от 2 до 5, получено: " + grades[i]);
                }
            }
            this.grades = new int[grades.length];
            for (int i = 0; i < grades.length; i++) {
                this.grades[i] = grades[i];
            }
        }
    }

    // геттер: возвращаем копию, чтобы нельзя было изменить оценки напрямую
    public int[] getGrades() {
        int[] copy = new int[grades.length];
        for (int i = 0; i < grades.length; i++) {
            copy[i] = grades[i];
        }
        return copy;
    }

    // добавление оценки с проверкой
    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5, получено: " + grade);
        }
        int[] newGrades = new int[grades.length + 1];
        for (int i = 0; i < grades.length; i++) {
            newGrades[i] = grades[i];
        }
        newGrades[grades.length] = grade;
        grades = newGrades;
    }

    // доп метод: средняя оценка студента
    public double averageGrade() {
        if (grades.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum = sum + grades[i];
        }
        return (double) sum / grades.length;
    }

    // задача 3.1.4: сравнение студентов по средней оценке
    public int compare(Student other) {
        double myAvg = averageGrade();
        double otherAvg = other.averageGrade();
        if (myAvg > otherAvg) {
            return 1;
        }
        if (myAvg < otherAvg) {
            return -1;
        }
        return 0;
    }

    // выводим как "Имя: [3,4,5]"
    public String toString() {
        String result = name + ": [";
        for (int i = 0; i < grades.length; i++) {
            result = result + grades[i];
            if (i < grades.length - 1) {
                result = result + ",";
            }
        }
        result = result + "]";
        return result;
    }
}