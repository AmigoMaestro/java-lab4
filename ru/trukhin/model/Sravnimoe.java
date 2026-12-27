package ru.trukhin.model;

// задача 3.1.3: обобщённый ссылочный тип Сравнимое
public interface Sravnimoe<T> {
    // метод сравнения
    int compare(T other);
}