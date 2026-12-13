package org.example;

public class StringHashTable {

    // Внутренний класс: узел односвязной цепочки (хранит ключ и значение)
    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Node[] buckets;   // Массив корзин (каждая корзина — голова цепочки)
    private int size;         // Количество пар ключ-значение
    private int capacity;     // Текущая ёмкость (длина массива)

    // Конструктор: начальная ёмкость не меньше 8
    public StringHashTable() {
        this.capacity = 8;
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    // Хеш-функция для строки (стандартная, полиномиальная)
    private int hash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = 31 * h + key.charAt(i);
        }
        return h;
    }

    // Вычисление индекса корзины (с учетом отрицательных хешей)
    private int getBucketIndex(String key, int cap) {
        return Math.floorMod(hash(key), cap);
    }

    // Добавление или обновление пары ключ-значение
    public void put(String key, String value) {
        int index = getBucketIndex(key, capacity);
        Node current = buckets[index];

        // Ищем ключ в цепочке. Если нашли — обновляем значение
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return; // Размер не увеличиваем
            }
            current = current.next;
        }

        // Ключа нет — добавляем новый узел в начало цепочки
        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;

        // Проверяем load factor (загрузку). Если > 0.75 — расширяем таблицу
        if ((double) size / capacity > 0.75) {
            resize();
        }
    }

    // Получение значения по ключу
    public String get(String key) {
        int index = getBucketIndex(key, capacity);
        Node current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null; // Не найдено
    }

    // Проверка наличия ключа
    public boolean containsKey(String key) {
        int index = getBucketIndex(key, capacity);
        Node current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Удаление пары по ключу
    public boolean remove(String key) {
        int index = getBucketIndex(key, capacity);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                // Если удаляем первый узел в цепочке
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false; // Не найдено
    }

    // Текущий размер (количество пар)
    public int size() {
        return size;
    }

    // Приватный метод расширения таблицы (удвоение + перераспределение)
    private void resize() {
        int newCapacity = capacity * 2;
        Node[] newBuckets = new Node[newCapacity];

        // Перебираем все старые корзины и переносим узлы в новые
        for (int i = 0; i < capacity; i++) {
            Node current = buckets[i];
            while (current != null) {
                Node nextNode = current.next; // Запоминаем следующий узел

                // Вычисляем новый индекс для этого ключа
                int newIndex = getBucketIndex(current.key, newCapacity);
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;

                current = nextNode;
            }
        }

        buckets = newBuckets;
        capacity = newCapacity;
    }
}
//Сложность:
//В среднем все операции O(1). В худшем случае O(n) из-за коллизий.