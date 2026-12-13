package org.example;

import java.util.Scanner;

public class Task3Cli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringHashTable table = new StringHashTable();

        // Читаем количество команд q
        if (!sc.hasNextInt()) {
            return;
        }
        int q = sc.nextInt();
        sc.nextLine(); // Съедаем остаток строки после числа

        // Выполняем q команд
        for (int i = 0; i < q; i++) {
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("ERROR");
                continue;
            }

            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            switch (command) {
                case "PUT":
                    if (parts.length != 3) {
                        System.out.println("ERROR");
                    } else {
                        table.put(parts[1], parts[2]);
                        System.out.println("OK");
                    }
                    break;
                case "GET":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        String val = table.get(parts[1]);
                        if (val == null) {
                            System.out.println("NOT FOUND");
                        } else {
                            System.out.println(val);
                        }
                    }
                    break;
                case "REMOVE":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        if (table.remove(parts[1])) {
                            System.out.println("OK");
                        } else {
                            System.out.println("NOT FOUND");
                        }
                    }
                    break;
                case "HAS":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(table.containsKey(parts[1]) ? "YES" : "NO");
                    }
                    break;
                case "SIZE":
                    if (parts.length != 1) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(table.size());
                    }
                    break;
                default:
                    System.out.println("ERROR");
            }
        }

        sc.close();
    }
}
//Сложность:
//Время: O(q)
//Память: O(1)