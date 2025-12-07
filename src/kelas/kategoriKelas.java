/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
/**
 *
 * @author akuni
 */
public class kategoriKelas extends koneksi{
  
    private String categoryName;
    private int categoryId;
    private final Connection cn;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public kategoriKelas(){
        cn = super.configDB();
    }
    
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
    
    public void tambahKategori(){
        query = "INSERT INTO category VALUES (?,?)";
        try {
            ps = cn.prepareStatement(query);
            ps.setInt(1, categoryId);
            ps.setString(2, categoryName);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Ditambahkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Ditambahkan");
        }
    }

    public void simpanKategori(){
        try {
            query = "INSERT INTO category VALUES (?, ?)";
            
            ps = cn.prepareStatement(query);
            ps.setInt(1, this.categoryId);
            ps.setString(2, this.categoryName);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Ditambahkan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error");
        }
    }
    
    public void ubahKategori(){
        query = "UPDATE category SET categoryName = ? WHERE categoryId = ?";
        try {  
            ps = cn.prepareStatement(query);
            ps.setString(1, this.categoryName);
            ps.setInt(2, this.categoryId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
        }
    }
    
    public void hapusKategori(){
        query = "DELETE FROM category WHERE categoryId = ?";
        try {
            ps = cn.prepareStatement(query);
            ps.setInt(1, this.categoryId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
        }
    }
    public ResultSet tampilKategori(){
         query = "SELECT * FROM category";
         try {
             st = cn.createStatement();
             rs = st.executeQuery(query);
             
             return rs;
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Data Gagal Ditampilkan");
         } 
          return rs;
    }
    public ResultSet dataComboBox(){
        try {
            query = "SELECT categoryName FROM category";
            
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }
    
    public ResultSet konversi(){
        try {
            query = "SELECT categoryId FROM category WHERE categoryName = ?";
            
            ps = cn.prepareStatement(query);
            ps.setString(1, this.categoryName);
            rs = ps.executeQuery();
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }
    
    public ResultSet autoID(){
        try {
            query = "SELECT categoryId AS ID FROM category ORDER BY categoryId DESC LIMIT 3";
            
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }
     
}
