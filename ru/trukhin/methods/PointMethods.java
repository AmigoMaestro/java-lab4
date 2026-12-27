package ru.trukhin.methods;

import ru.trukhin.geometry.Point3D;
import ru.trukhin.model.Box;

// задача 3.2.3: начало отсчета
public class PointMethods {

    // ? super Point3D позволяет передавать Box<Point3D>, Box<Point>, Box<Object>
    public static void putPoint(Box<? super Point3D> box) {
        box.put(new Point3D(1.0, 2.0, 3.0));
    }
}