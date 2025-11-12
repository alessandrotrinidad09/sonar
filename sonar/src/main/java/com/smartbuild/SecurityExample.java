package com.smartbuild;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SecurityExample {

    public static void main(String[] args) {
        String password = "admin123"; // ❌ Vulnerabilidad: credencial en texto plano
        String url = "jdbc:mysql://localhost:3306/smartbuild";
        String username = "root";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Conexión exitosa");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("Resultado: " + dividir(5, 0)); // ❌ posible división por cero
    }

    public static int dividir(int a, int b) {
        return a / b; // ❌ Error lógico: posible ArithmeticException
    }
}
