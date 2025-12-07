/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author akuni
 */
public class produkKelas extends koneksi{
    private String productName, productDescription;
    private int productId, productCategory, productPrice;
    
    private Connection cn = null;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public produkKelas(){
        cn = super.configDB();
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public PreparedStatement getPs() {
        return ps;
    }

    public void setPs(PreparedStatement ps) {
        this.ps = ps;
    }

    public Statement getSt() {
        return st;
    }

    public void setSt(Statement st) {
        this.st = st;
    }

    public ResultSet getRs() {
        return rs;
    }

    public void setRs(ResultSet rs) {
        this.rs = rs;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }
    
    public ResultSet tampilProduk(){
         query = "SELECT p.productId, p.productName, c.categoryName, p.productDescription,"
                    + "p.productPrice FROM product p JOIN category c ON p.productCategory = c.categoryId";
        try {
            st = cn.createStatement();
            rs = st.executeQuery(query);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
        }
        return rs;
        }
    
    public void tambahProduk(){
        query = "INSERT INTO product VALUES (?, ?, ?, ?, ?)";
        try {
            ps = cn.prepareStatement(query);
            ps.setInt(1, productId);
            ps.setString(2, productName);
            ps.setInt(3, productCategory);
            ps.setString(4, productDescription);
            ps.setInt(5, productPrice);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
            System.out.println(e);
        }
    }
    
    public void ubahProduk(){
        try {
            query = "UPDATE product SET productName = ?, productCategory = ?, productDescription = ?,"
                    + "productPrice = ? WHERE productId = ?";
            
            ps = cn.prepareStatement(query);
            ps.setString(1, productName);
            ps.setInt(2, productCategory);
            ps.setString(3, productDescription);
            ps.setInt(4, productPrice);
            ps.setInt(5, this.productId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
        }
    }
    
    public void hapusProduk(){
        query = "DELETE FROM product WHERE productId = ?";
        try {
            ps = cn.prepareStatement(query);
            ps.setInt(1, productId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal");
        }
    }
    
    public ResultSet autoId(){
        try {
            query = "SELECT productId AS ID FROM product ORDER BY productId DESC LIMIT 3";
            
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error");
        }
        return rs;
    }
}