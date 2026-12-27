package ru.trukhin.methods;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// задача 3.3: обобщённые методы
public class GenericMethods {

    // задача 3.3.1: функция
    // принимает список T и объект с методом apply, возвращает список P
    public static <T, P> List<P> map(List<T> list, Function<T, P> func) {
        List<P> result = new ArrayList<P>();
        for (int i = 0; i < list.size(); i++) {
            result.add(func.apply(list.get(i)));
        }
        return result;
    }

    // задача 3.3.2: фильтр
    // принимает список T и объект с методом test, возвращает отфильтрованный список T
    public static <T> List<T> filter(List<T> list, Predicate<T> pred) {
        List<T> result = new ArrayList<T>();
        for (int i = 0; i < list.size(); i++) {
            T item = list.get(i);
            if (pred.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // задача 3.3.3: сокращение
    // identity нужен, чтобы пустой список возвращал безопасное значение, а не null и без ошибок
    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> reducer) {
        if (list == null) {
            return identity;
        }
        T acc = identity;
        for (int i = 0; i < list.size(); i++) {
            acc = reducer.apply(acc, list.get(i));
        }
        return acc;
    }

    // задача 3.3.4: коллекционирование
    // принимает список T, способ создания коллекции и способ добавления элементов
    public static <T, R, C extends Collection<R>> C collect(
            List<T> list,
            Supplier<C> supplier,
            BiConsumer<C, T> adder) {
        C result = supplier.get();
        for (int i = 0; i < list.size(); i++) {
            adder.accept(result, list.get(i));
        }
        return result;
    }
}