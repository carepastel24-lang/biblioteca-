/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca.modelo;

import jakarta.jms.Connection;
import jakarta.jms.JMSException;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
public class ConexionDao {
   

    // Declaramos variables para la conexion con la base de datos;
    public static final String url="jdbc:mysql://localhost:3306/libreria";
    public static final String username ="root";
    public static final String pass="Sena2025..";
    
    // creamos una función para conectarnos a la base de datos
    
    public static Connection ObtenerConexion(){
          Connection conn = null;
            try {
                  Class.forName("com.mysql.cj.jdbc.Driver");
                  conn = (Connection) DriverManager.getConnection(url,username,pass);
              } catch (ClassNotFoundException | SQLException e) {
                  System.out.println("Error: " + e.getMessage());
              }

              return conn;
    }
    // ----- AGREGA ESTO DENTRO DE ConexionDao.java, al final -----
public static void main(String[] args) {
    Connection conn = ObtenerConexion();
    if (conn != null) {
        System.out.println("✅ Conexión OK");
        try { conn.close(); } catch (JMSException e) {}
    } else {
        System.out.println("❌ Conexión fallida");
    }
}
}
    

