/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.praktikum_10;

import java.sql.*;
import java.sql.DriverManager;

/**
 *
 * @author Alghifari Ramadhan
 */
public class MainProgram {
    public static void main(String[] args){
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/perpustakaan", "root", "");
            System.out.println("Database 'perpustakaan' berhasil dipastikan!");
            System.out.println("Tabel 'buku' berhasil dipastikan\n");
            
            String sqlInsert = "INSERT INTO buku (kode_buku, judul_buku, pengarang, tahun_terbit, stok) VALUES (?,?,?,?,?)";
            PreparedStatement psInsert =  conn.prepareStatement(sqlInsert);
            
//          // Data 1
            psInsert.setString(1, "BK-001");
            psInsert.setString(2, "Laskar Pelangi");
            psInsert.setString(3, "Andrea Hirata");
            psInsert.setInt(4, 2005);
            psInsert.setInt(5, 10);
            
            psInsert.executeUpdate();
            
            // Data 2
            psInsert.setString(1, "BK-002");
            psInsert.setString(2, "Bumi Manusia");
            psInsert.setString(3, "Pramoedya Ananta Toer");
            psInsert.setInt(4, 1980);
            psInsert.setInt(5, 5);
            
            psInsert.executeUpdate();
            
            System.out.println("-> Data buku baru berhasil ditambahkan!\n");
            
            System.out.println("--- DAFTAR KOLEKSI BUKU ---");
            String sqlSelect = "SELECT * FROM buku";
            PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
            ResultSet rs = psSelect.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString("kode_buku") + " | " + rs.getString("judul_buku") + " | " + rs.getString("pengarang") + " | " + rs.getInt("tahun_terbit") + " | " + rs.getInt("stok"));
            }
            
            String sqlUpdate = "UPDATE buku SET stok=? WHERE kode_buku=?";
            PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
            String kode_buku = "BK-002";
            
            psUpdate.setInt(1, 20);
            psUpdate.setString(2, kode_buku);
            
            psUpdate.executeUpdate();
            System.out.println("\nStok buku dengan kode " + kode_buku + " berhasil diperbarui");
            
            String sqlDelete = "DELETE FROM buku WHERE kode_buku=?";
            PreparedStatement psDelete = conn.prepareStatement(sqlDelete);
            psDelete.setString(1, "BK-001");
            
            psDelete.executeUpdate();
            System.out.println("Buku dengan kode BK-001 berhasil dihapus!\n");
            
            System.out.println("--- DAFTAR KOLEKSI BUKU ---");
            String sqlSelectNew = "SELECT * FROM buku";
            PreparedStatement psSelectNew = conn.prepareStatement(sqlSelectNew);
            ResultSet rsNew = psSelectNew.executeQuery();
            
            while(rsNew.next()){
                System.out.println(rsNew.getString("kode_buku") + " | " + rsNew.getString("judul_buku") + " | " + rsNew.getString("pengarang") + " | " + rsNew.getInt("tahun_terbit") + " | " + rsNew.getInt("stok"));
            }
            
            conn.close();
            psInsert.close();
            psUpdate.close();
            psSelect.close();
            psSelectNew.close();
        }catch(SQLException e){
            System.err.println("Error: "+e.getMessage());
        }
    }
}
