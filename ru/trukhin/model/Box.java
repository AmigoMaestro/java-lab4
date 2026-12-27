package ru.trukhin.model;

// задача 3.1.1: обобщённая коробка
public class Box<T> {
    private T item;
    private boolean filled;

    // конструктор по умолчанию: коробка пуста
    public Box() {
        this.item = null;
        this.filled = false;
    }

    // положить объект: если не пуста - исключение
    public void put(T item) {
        if (filled) {
            throw new IllegalStateException("Коробка не пуста");
        }
        this.item = item;
        this.filled = true;
    }

    // забрать объект: если пуста - исключение; ссылку обнуляем
    public T take() {
        if (!filled) {
            throw new IllegalStateException("Коробка пуста");
        }
        T tmp = item;
        item = null;
        filled = false;
        return tmp;
    }

    // доп метод: проверка на заполненность
    public boolean isFilled() {
        return filled;
    }

    // строковое представление
    public String toString() {
        if (filled) {
            return "Box[" + item + "]";
        }
        return "Box[пусто]";
    }
}