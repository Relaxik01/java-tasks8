package org.example;

public class Task3Test {
    public static void main(String[] args) {
        System.out.println("--- Тестирование StringHashTable ---");

        StringHashTable table = new StringHashTable();

        // 1. Пустая таблица
        check(table.size() == 0, "Новая таблица пуста");
        check(table.get("apple") == null, "GET на пустой таблице возвращает null (NOT FOUND)");
        check(!table.containsKey("apple"), "HAS на пустой таблице возвращает false");
        check(!table.remove("apple"), "REMOVE на пустой таблице возвращает false");

        // 2. Добавление и получение
        table.put("apple", "red");
        check(table.size() == 1, "Размер после добавления apple = 1");
        check("red".equals(table.get("apple")), "GET apple возвращает 'red'");
        check(table.containsKey("apple"), "HAS apple возвращает true");

        // 3. Обновление значения по существующему ключу
        table.put("apple", "green");
        check(table.size() == 1, "Размер не изменился после обновления");
        check("green".equals(table.get("apple")), "GET apple возвращает 'green'");

        // 4. Коллизии (ключи, хеши которых могут совпасть по индексу)
        table.put("banana", "yellow");
        table.put("cherry", "dark red");
        check("yellow".equals(table.get("banana")), "GET banana возвращает 'yellow'");
        check("dark red".equals(table.get("cherry")), "GET cherry возвращает 'dark red'");

        // 5. Удаление (разные позиции в цепочке)
        // Сначала удалим "cherry" (в голове цепочки или в середине)
        check(table.remove("cherry"), "REMOVE cherry вернул true");
        check(table.get("cherry") == null, "GET cherry после удаления = null");

        // 6. Отсутствующий ключ
        check(!table.containsKey("durian"), "HAS durian = false");
        check(table.get("durian") == null, "GET durian = null");

        // 7. Расширение таблицы (load factor > 0.75)
        // Добавим много ключей, чтобы спровоцировать resize
        for (int i = 0; i < 50; i++) {
            table.put("key" + i, "value" + i);
        }
        check(table.size() == 52, "Размер после добавления 50 элементов = 52"); // 2 старых + 50
        check("value49".equals(table.get("key49")), "GET key49 возвращает 'value49'");

        System.out.println("--- Тестирование завершено ---");
    }

    static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("[OK] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
        }
    }
}
//Сложность:
//Время: O(T), где T - количество проверок в тестах.