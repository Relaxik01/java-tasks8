package org.example;

import java.util.Scanner;

public class Task2 {

    // Основание и модуль по условию
    private static final int BASE = 31;
    private static final long MOD = 1000000007L;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Читаем две строки: текст и образец
        String text = sc.nextLine();
        String pattern = sc.nextLine();

        // Ищем последнее вхождение
        int result = findLastOccurrence(text, pattern);

        // Выводим результат (индекс или -1)
        System.out.println(result);
        sc.close();
    }

    // Метод поиска последнего вхождения (Рабин-Карп)
    public static int findLastOccurrence(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        // Если образец длиннее текста, совпадений нет
        if (m > n) {
            return -1;
        }

        // Вычисляем BASE^(m-1) по модулю MOD для быстрого сдвига окна
        long power = 1;
        for (int i = 0; i < m - 1; i++) {
            power = (power * BASE) % MOD;
        }

        // Вычисляем хеш для образца и для первого окна текста
        long patternHash = 0;
        long windowHash = 0;
        for (int i = 0; i < m; i++) {
            // Код символа: 'a'=1, 'b'=2, ..., 'z'=26
            int charCode = pattern.charAt(i) - 'a' + 1;
            patternHash = (patternHash * BASE + charCode) % MOD;

            charCode = text.charAt(i) - 'a' + 1;
            windowHash = (windowHash * BASE + charCode) % MOD;
        }

        // Будем искать с конца, чтобы найти именно последнее вхождение
        // Или можно искать с начала и запоминать последнее найденное
        int lastIndex = -1;

        // Проверяем первое окно (с индексом 0)
        if (windowHash == patternHash) {
            if (checkEqual(text, pattern, 0)) {
                lastIndex = 0;
            }
        }

        // Сдвигаем окно по тексту (начиная с индекса 1)
        for (int i = 1; i <= n - m; i++) {
            // Обновляем хеш окна за O(1):
            // 1. Убираем первый символ старого окна (с учетом веса BASE^(m-1))
            int oldCharCode = text.charAt(i - 1) - 'a' + 1;
            // 2. Добавляем новый символ в конец
            int newCharCode = text.charAt(i + m - 1) - 'a' + 1;

            // Формула сдвига хеша:
            windowHash = (windowHash - (oldCharCode * power) % MOD + MOD) % MOD;
            windowHash = (windowHash * BASE + newCharCode) % MOD;

            // Если хеши совпали, проверяем символы (защита от коллизий)
            if (windowHash == patternHash) {
                if (checkEqual(text, pattern, i)) {
                    lastIndex = i; // запоминаем последнее найденное
                }
            }
        }

        return lastIndex;
    }

    // Проверка совпадения символов вручную (при совпадении хешей)
    private static boolean checkEqual(String text, String pattern, int start) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
//Сложность:
//Время: В среднем O(n+m), где n - длина текста, m - длина образца. Может деградировать до O(n*m)
//Память: O(1)