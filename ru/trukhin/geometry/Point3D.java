package ru.trukhin.geometry;

// задача 3.5: трехмерная точка
public class Point3D extends Point {
    private double z;

    // конструктор
    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    // выводим в формате {x;y;z}
    public String toString() {
        return "{" + getX() + ";" + getY() + ";" + z + "}";
    }
}