package org.example.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BDConnect {

    private static final String URL = "jdbc:h2:mem:testdb";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initDatabase() {
        String createTableSql = loadSqlFromResources("/template/sqlCreateDB");

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSql);
            System.out.println("База и таблица готовы");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static String loadSqlFromResources(String path) {
        try (InputStream is = BDConnect.class.getResourceAsStream(path)) {
            if (is == null) {
                throw new IllegalArgumentException("Файл не найден в resources: " + path);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении SQL-файла: " + path, e);
        }
    }

}
