/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author akuni
 */
public class koneksi {
    private Connection mysqlconfig;
    public Connection configDB(){//agar bisa dipanggil
        try {
            String url="jdbc:mysql://localhost:3306/crudOop_067";
            String user="root";
            String pass="";
            mysqlconfig=DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return mysqlconfig;//non void method
    }
}
