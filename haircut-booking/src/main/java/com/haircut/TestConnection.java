// Tạo file: src/test/java/com/haircut/TestConnection.java
package com.haircut;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/haircut_booking";
        String user = "root";
        String password = "123456";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Kết nối MySQL THÀNH CÔNG!");
            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Lỗi kết nối: " + e.getMessage());
        }
    }
}