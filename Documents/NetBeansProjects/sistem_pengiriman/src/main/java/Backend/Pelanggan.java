/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Backend;

/**
 *
 * @author ghozali
 */
import java.sql.*;
import java.util.ArrayList;

public class Pelanggan {
    private int idPelanggan;
    private String nama;
    private String alamat;
    private String telepon;

    public Pelanggan() {
    }

    public Pelanggan(String nama, String alamat, String telepon) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    // Getter & Setter
    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    // ======================= GET BY ID =======================
    public static Pelanggan getById(int id) {
        Pelanggan p = null;
        ResultSet rs = DBHelper.selectQuery(
            "SELECT * FROM pelanggan WHERE id_pelanggan = " + id);

        try {
            if (rs.next()) {
                p = new Pelanggan();
                p.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setTelepon(rs.getString("telepon"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    // ======================= GET ALL =======================
    public static ArrayList<Pelanggan> getAll() {
        ArrayList<Pelanggan> list = new ArrayList<>();

        ResultSet rs = DBHelper.selectQuery("SELECT * FROM pelanggan ORDER BY id_pelanggan ASC");

        try {
            while (rs.next()) {
                Pelanggan p = new Pelanggan();
                p.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setTelepon(rs.getString("telepon"));

                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ======================= SEARCH =======================
    public static ArrayList<Pelanggan> search(String keyword) {
        ArrayList<Pelanggan> list = new ArrayList<>();

        String sql = "SELECT * FROM pelanggan WHERE nama LIKE '%" + keyword + "%' "
                   + "OR alamat LIKE '%" + keyword + "%' "
                   + "OR telepon LIKE '%" + keyword + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Pelanggan p = new Pelanggan();
                p.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setNama(rs.getString("nama"));
                p.setAlamat(rs.getString("alamat"));
                p.setTelepon(rs.getString("telepon"));

                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ======================= SAVE (INSERT / UPDATE) =======================
    public void save() {
        if (this.idPelanggan == 0) {
            // INSERT
            String sql = "INSERT INTO pelanggan (nama, alamat, telepon) VALUES ("
                + "'" + this.nama + "', "
                + "'" + this.alamat + "', "
                + "'" + this.telepon + "'"
                + ")";

            this.idPelanggan = DBHelper.insertQueryGetId(sql);

        } else {
            // UPDATE
            String sql = "UPDATE pelanggan SET "
                + "nama = '" + this.nama + "', "
                + "alamat = '" + this.alamat + "', "
                + "telepon = '" + this.telepon + "' "
                + "WHERE id_pelanggan = " + this.idPelanggan;

            DBHelper.executeQuery(sql);
        }
    }

    // ======================= DELETE =======================
    public void delete() {
        String sql = "DELETE FROM pelanggan WHERE id_pelanggan = " + this.idPelanggan;
        DBHelper.executeQuery(sql);
    }
    
    public static Pelanggan getByNama(String nama) {
    Pelanggan p = new Pelanggan();
    ResultSet rs = DBHelper.selectQuery("SELECT * FROM pelanggan WHERE nama = '" + nama + "'");
    try {
        if (rs.next()) {
            p = new Pelanggan();
            p.setIdPelanggan(rs.getInt("id_pelanggan"));
            p.setNama(rs.getString("nama"));
            p.setAlamat(rs.getString("alamat"));
            p.setTelepon(rs.getString("telepon"));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return p;
}


    @Override
    public String toString() {
        return this.nama;
    }
}

