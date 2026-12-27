package ru.trukhin.geometry;

// задача 1.1.1: двумерная точка
public class Point {
    private double x;
    private double y;

    // конструктор
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // геттеры и сеттеры
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // выводим в формате {x;y}
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}