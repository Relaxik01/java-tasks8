package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1 {

    // Отдельный класс: IntMinHeap (куча на динамическом массиве)
    static class IntMinHeap {
        private int[] data;
        private int size;
        // Правило сравнения. Возвращает true, если a < b
        private final java.util.Comparator<Integer> comparator;

        // Конструктор: по умолчанию начальная емкость 10
        public IntMinHeap(java.util.Comparator<Integer> comparator) {
            this.comparator = comparator;
            this.data = new int[10];
            this.size = 0;
        }

        public int size() {
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        // Добавление элемента
        public void add(int value) {
            // Если места нет — увеличиваем массив в 2 раза
            if (size == data.length) {
                int[] newData = new int[data.length * 2];
                System.arraycopy(data, 0, newData, 0, size);
                data = newData;
            }
            data[size] = value;
            siftUp(size);
            size++;
        }

        // Просмотр минимального элемента (без удаления)
        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Куча пуста!");
            }
            return data[0];
        }

        // Удаление и возврат минимального элемента
        public int removeMin() {
            if (isEmpty()) {
                throw new IllegalStateException("Куча пуста!");
            }
            int min = data[0];
            size--;
            if (size > 0) {
                data[0] = data[size];
                siftDown(0);
            }
            return min;
        }

        // Поднимаем элемент вверх, пока он меньше родителя
        private void siftUp(int index) {
            while (index > 0) {
                int parent = (index - 1) / 2;
                if (comparator.compare(data[index], data[parent]) < 0) {
                    swap(index, parent);
                    index = parent;
                } else {
                    break;
                }
            }
        }

        // Опускаем элемент вниз, пока он больше кого-то из детей
        private void siftDown(int index) {
            while (true) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                int smallest = index;

                if (left < size && comparator.compare(data[left], data[smallest]) < 0) {
                    smallest = left;
                }
                if (right < size && comparator.compare(data[right], data[smallest]) < 0) {
                    smallest = right;
                }

                if (smallest != index) {
                    swap(index, smallest);
                    index = smallest;
                } else {
                    break;
                }
            }
        }

        private void swap(int i, int j) {
            int temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }

    // Основная программа
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Читаем k и количество элементов n
        int k = sc.nextInt();
        int n = sc.nextInt();

        // Правило сравнения для "ближайших к нулю":
        // Сначала сравниваем по модулю (abs). Если модули равны — по самому значению.
        java.util.Comparator<Integer> comp = (a, b) -> {
            int absA = Math.abs(a);
            int absB = Math.abs(b);
            if (absA != absB) {
                return Integer.compare(absA, absB);
            }
            return Integer.compare(a, b);
        };

        // Создаем нашу кучу с этим правилом
        IntMinHeap heap = new IntMinHeap(comp);

        // Добавляем все числа в кучу
        for (int i = 0; i < n; i++) {
            heap.add(sc.nextInt());
        }

        // Извлекаем k минимумов (самых близких к нулю)
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k && !heap.isEmpty(); i++) {
            result.add(heap.removeMin());
        }

        // Выводим результат
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.get(i));
        }
        System.out.println();

        sc.close();
    }
}
//Сложногсть:
//Добавление: O(log n) (подъем по дереву).
//Удаление минимума: O(log n) (спуск по дереву)
//Итоговая сложность: O(n log(n) + k log(n))