package ru.trukhin.main;

import ru.trukhin.geometry.*;
import ru.trukhin.methods.*;
import ru.trukhin.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {

    // доп метод: чтение целого числа с проверкой ввода
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    // доп метод: чтение имени (без цифр, непустое)
    private static String readName(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s.length() == 0) {
                System.out.println("Ошибка! Строка не может быть пустой.");
                continue;
            }
            boolean hasLetter = false;
            boolean hasDigit = false;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isLetter(c)) hasLetter = true;
                if (Character.isDigit(c)) hasDigit = true;
            }
            if (hasDigit) {
                System.out.println("Ошибка! Имя не должно содержать цифры.");
                continue;
            }
            if (!hasLetter) {
                System.out.println("Ошибка! Имя должно содержать хотя бы одну букву.");
                continue;
            }
            return s;
        }
    }

    // доп метод: чтение студента с клавиатуры
    private static Student readStudent(Scanner sc, String label) {
        System.out.println(label + ":");
        String name = readName(sc, "  Имя: ");
        int count = readInt(sc, "  Количество оценок: ");
        while (count < 0) {
            System.out.println("Ошибка! Количество не может быть отрицательным.");
            count = readInt(sc, "  Количество оценок: ");
        }
        int[] grades = new int[count];
        for (int i = 0; i < count; i++) {
            while (true) {
                int g = readInt(sc, "  Оценка " + (i + 1) + " (2-5): ");
                if (g >= 2 && g <= 5) {
                    grades[i] = g;
                    break;
                }
                System.out.println("Ошибка! Оценка должна быть от 2 до 5.");
            }
        }
        return new Student(name, grades);
    }

    // доп метод: ожидание нажатия Enter
    private static void pressEnter(Scanner sc) {
        System.out.print("\nНажмите Enter для возврата в меню...");
        sc.nextLine();
    }

    // доп метод: печать меню
    private static void printMenu() {
        System.out.println("  Лабораторная работа №4, вариант 9\n");
        System.out.println("  1. Задание 1.3 + 1.4  - Сравнимый студент");
        System.out.println("  2. Задание 2.3  - Начало отсчета");
        System.out.println("  3. Задание 3.1  - Функция");
        System.out.println("  4. Задание 3.2  - Фильтр");
        System.out.println("  5. Задание 3.3  - Сокращение");
        System.out.println("  6. Задание 3.4  - Коллекционирование");
        System.out.println("  7. Показать всё подряд");
        System.out.println("  0. Выход");
    }

    // демонстрация задач 1.3 и 1.4 (Сравнимое и Сравнимый студент)
    private static void demoStudentCompare(Scanner sc) {
        System.out.println("\nЗадание 1.3 + 1.4: Сравнимый студент");
        Student s1 = readStudent(sc, "Студент 1");
        Student s2 = readStudent(sc, "Студент 2");

        System.out.println("Студент 1: " + s1 + " | средний балл: " + s1.averageGrade());
        System.out.println("Студент 2: " + s2 + " | средний балл: " + s2.averageGrade());
        System.out.println("Результат сравнения (s1.compare(s2)): " + s1.compare(s2));

        System.out.println("Проверка равенства (s1.compare(s1)): " + s1.compare(s1));
    }

    // демонстрация задачи 2.3 (Начало отсчета)
    private static void demoPutPoint() {
        System.out.println("\nЗадание 2.3: Начало отсчета");

        Box<Point3D> box3d = new Box<Point3D>();
        PointMethods.putPoint(box3d);
        System.out.println("Из Box<Point3D> извлечено: " + box3d.take());

        Box<Point> box2d = new Box<Point>();
        PointMethods.putPoint(box2d);
        System.out.println("Из Box<Point> извлечено: " + box2d.take());

        // кладём обычную 2D-точку в Box<Point> вручную
        Box<Point> box2dManual = new Box<Point>();
        box2dManual.put(new Point(5.0, 6.0));
        System.out.println("Вручную в Box<Point>: " + box2dManual.take());
    }

    // демонстрация задачи 3.1 (Функция)
    private static void demoMap() {
        System.out.println("\nЗадание 3.1: Функция");

        // 1) строки -> их длины
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> lengths = GenericMethods.map(strings, s -> s.length());
        System.out.println("Строки: " + strings);
        System.out.println("Длины строк: " + lengths);

        // 2) числа -> модули
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<Integer> absNums = GenericMethods.map(nums, x -> Math.abs(x));
        System.out.println("Числа: " + nums);
        System.out.println("Модули: " + absNums);

        // 3) массивы -> максимумы
        List<int[]> arrays = new ArrayList<int[]>();
        arrays.add(new int[]{1, 5, 3});
        arrays.add(new int[]{-10, -2});
        arrays.add(new int[]{4, 4, 9, 1});
        List<Integer> maxes = GenericMethods.map(arrays, arr -> {
            int max = arr[0];
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            return max;
        });
        System.out.println("Максимумы массивов: " + maxes);
    }

    // демонстрация задачи 3.2 (Фильтр)
    private static void demoFilter() {
        System.out.println("\nЗадание 3.2: Фильтр");

        // 1) строки длиной >= 3
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        List<String> longStrings = GenericMethods.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки длиной >= 3: " + longStrings);

        // 2) Только неположительные числа
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<Integer> nonPositive = GenericMethods.filter(nums, x -> x <= 0);
        System.out.println("Неположительные числа: " + nonPositive);

        // 3) массивы без положительных элементов
        List<int[]> arrays = new ArrayList<int[]>();
        arrays.add(new int[]{1, 5, 3});
        arrays.add(new int[]{-10, -2});
        arrays.add(new int[]{-4, -1});
        List<int[]> noPositiveArrays = GenericMethods.filter(arrays, arr -> {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0) {
                    return false;
                }
            }
            return true;
        });
        System.out.println("Количество массивов без положительных элементов: " + noPositiveArrays.size());
    }

    // демонстрация задачи 3.3 (Сокращение)
    private static void demoReduce() {
        System.out.println("\nЗадание 3.3: Сокращение");

        // 1) склейка строк
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        String joined = GenericMethods.reduce(strings, "", (a, b) -> a + b);
        System.out.println("Склеенная строка: " + joined);

        // 2) сумма чисел
        List<Integer> nums = Arrays.asList(1, -3, 7);
        Integer sum = GenericMethods.reduce(nums, 0, (a, b) -> a + b);
        System.out.println("Сумма чисел: " + sum);

        // 3) общее количество элементов в списке списков (через map + reduce)
        List<List<Integer>> listOfLists = new ArrayList<List<Integer>>();
        listOfLists.add(Arrays.asList(1, 2));
        listOfLists.add(Arrays.asList(3, 4, 5));
        listOfLists.add(Arrays.asList(6));
        List<Integer> sizes = GenericMethods.map(listOfLists, list -> list.size());
        Integer totalCount = GenericMethods.reduce(sizes, 0, (a, b) -> a + b);
        System.out.println("Общее количество элементов: " + totalCount);

        // проверка пустого списка
        List<String> empty = new ArrayList<String>();
        String emptyResult = GenericMethods.reduce(empty, "", (a, b) -> a + b);
        System.out.println("Пустой список -> \"" + emptyResult + "\"");
    }

    // демонстрация задачи 3.4 (Коллекционирование)
    private static void demoCollect() {
        System.out.println("\nЗадание 3.4: Коллекционирование");

        // 1) числа -> два подсписка: положительные и неположительные
        List<Integer> nums = Arrays.asList(1, -3, 7);
        List<List<Integer>> split = GenericMethods.collect(
                nums,
                () -> {
                    List<List<Integer>> res = new ArrayList<List<Integer>>();
                    res.add(new ArrayList<Integer>());
                    res.add(new ArrayList<Integer>());
                    return res;
                },
                (c, x) -> {
                    if (x > 0) {
                        c.get(0).add(x);
                    } else {
                        c.get(1).add(x);
                    }
                }
        );
        System.out.println("Числа по знаку: " + split);

        // 2) строки -> подсписки по одинаковой длине
        List<String> words = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        List<List<String>> byLength = GenericMethods.collect(
                words,
                () -> new ArrayList<List<String>>(),
                (c, s) -> {
                    for (int i = 0; i < c.size(); i++) {
                        if (c.get(i).get(0).length() == s.length()) {
                            c.get(i).add(s);
                            return;
                        }
                    }
                    List<String> sub = new ArrayList<String>();
                    sub.add(s);
                    c.add(sub);
                }
        );
        System.out.println("Строки по длине: " + byLength);

        // 3) строки с дубликатами -> множество без дубликатов
        List<String> withDup = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = GenericMethods.collect(
                withDup,
                () -> new HashSet<String>(),
                (set, s) -> set.add(s)
        );
        System.out.println("Set без дубликатов: " + unique);
    }

    // показать всё подряд
    private static void demoAll(Scanner sc) {
        demoStudentCompare(sc);
        demoPutPoint();
        demoMap();
        demoFilter();
        demoReduce();
        demoCollect();
    }

    // точка входа + меню
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = readInt(sc, "Выберите пункт: ");

            switch (choice) {
                case 1: demoStudentCompare(sc); break;
                case 2: demoPutPoint(); break;
                case 3: demoMap(); break;
                case 4: demoFilter(); break;
                case 5: demoReduce(); break;
                case 6: demoCollect(); break;
                case 7: demoAll(sc); break;
                case 0: exit = true; break;
                default: System.out.println("Нет такого пункта.");
            }

            if (!exit) {
                pressEnter(sc);
            }
        }

        System.out.println("Программа завершена.");
    }
}