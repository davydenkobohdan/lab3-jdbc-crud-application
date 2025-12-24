package com.example.lab3_db;

import java.sql.*;

public class VulnerableDAO {
    private Connection connection;

    public VulnerableDAO(Connection connection) {
        this.connection = connection;
    }

    // Універсальний метод для виконання будь-якого SQL вручну
    // Це відповідає вимозі 1.3.2: "написати SQL-запит повністю вручну"
    public void executeRawSQL(String sql) {
        try {
            Statement stmt = connection.createStatement();
            System.out.println(">> Виконуємо RAW SQL: " + sql);

            // Метод execute() повертає true, якщо це SELECT (є результат), і false, якщо це UPDATE/INSERT/DELETE
            boolean hasResultSet = stmt.execute(sql);

            if (hasResultSet) {
                // Якщо це вибірка (SELECT)
                ResultSet rs = stmt.getResultSet();
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                // Виводимо заголовок
                System.out.println("\n--- РЕЗУЛЬТАТ ЗАПИТУ ---");
                while (rs.next()) {
                    for (int i = 1; i <= columnCount; i++) {
                        String colName = metaData.getColumnName(i);
                        String value = rs.getString(i);
                        System.out.print(colName + "=" + value + "  |  ");
                    }
                    System.out.println(); // Новий рядок
                }
                System.out.println("------------------------\n");
            } else {
                // Якщо це оновлення (INSERT, UPDATE, DELETE)
                int updates = stmt.getUpdateCount();
                System.out.println(">> Запит виконано. Змінено рядків: " + updates + "\n");
            }

        } catch (SQLException e) {
            System.out.println("!!! SQL ПОМИЛКА: " + e.getMessage());
        }
    }

    // Старий метод для пошуку (можна залишити для історії)
    public void findDistrictByName(String districtName) {
        String sql = "SELECT * FROM district WHERE name = '" + districtName + "'";
        executeRawSQL(sql);
    }
}