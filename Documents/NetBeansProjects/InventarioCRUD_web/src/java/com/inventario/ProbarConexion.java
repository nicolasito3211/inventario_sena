package com.inventario;

import java.sql.Connection;
import java.sql.DriverManager;

public class ProbarConexion {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Inventario2?useSSL=false&serverTimezone=UTC", 
                "root", "3211"
            );
            if(conn != null){
                System.out.println("¡Conectado a la base de datos!");
            }
            conn.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
