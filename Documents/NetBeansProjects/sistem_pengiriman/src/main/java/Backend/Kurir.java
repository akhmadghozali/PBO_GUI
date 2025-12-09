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

public class Kurir {
    private int idKurir;
    private String nama;
    private String noTelepon;
    private String kendaraan;

    public Kurir() {
    }

    public Kurir(String nama, String noTelepon, String kendaraan) {
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.kendaraan = kendaraan;
    }

    // ================= GETTER & SETTER =================
    public int getIdKurir() {
        return idKurir;
    }

    public void setIdKurir(int idKurir) {
        this.idKurir = idKurir;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getKendaraan() {
        return kendaraan;
    }

    public void setKendaraan(String kendaraan) {
        this.kendaraan = kendaraan;
    }

    // ================= GET BY ID =================
    public static Kurir getById(int id) {
        Kurir k = null;

        ResultSet rs = DBHelper.selectQuery(
            "SELECT * FROM kurir WHERE id_kurir = " + id);

        try {
            if (rs.next()) {
                k = new Kurir();
                k.setIdKurir(rs.getInt("id_kurir"));
                k.setNama(rs.getString("nama"));
                k.setNoTelepon(rs.getString("no_telepon"));
                k.setKendaraan(rs.getString("kendaraan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return k;
    }

    // ================= GET ALL =================
    public static ArrayList<Kurir> getAll() {
        ArrayList<Kurir> list = new ArrayList<>();

        ResultSet rs = DBHelper.selectQuery("SELECT * FROM kurir ORDER BY id_kurir ASC");

        try {
            while (rs.next()) {
                Kurir k = new Kurir();
                k.setIdKurir(rs.getInt("id_kurir"));
                k.setNama(rs.getString("nama"));
                k.setNoTelepon(rs.getString("no_telepon"));
                k.setKendaraan(rs.getString("kendaraan"));

                list.add(k);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SEARCH =================
    public static ArrayList<Kurir> search(String keyword) {
        ArrayList<Kurir> list = new ArrayList<>();

        String sql = "SELECT * FROM kurir WHERE "
                   + "nama LIKE '%" + keyword + "%' OR "
                   + "no_telepon LIKE '%" + keyword + "%' OR "
                   + "kendaraan LIKE '%" + keyword + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Kurir k = new Kurir();
                k.setIdKurir(rs.getInt("id_kurir"));
                k.setNama(rs.getString("nama"));
                k.setNoTelepon(rs.getString("no_telepon"));
                k.setKendaraan(rs.getString("kendaraan"));

                list.add(k);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SAVE (INSERT / UPDATE) =================
    public void save() {
        if (this.idKurir == 0) {
            // INSERT
            String sql = "INSERT INTO kurir (nama, no_telepon, kendaraan) VALUES ("
                + "'" + this.nama + "', "
                + "'" + this.noTelepon + "', "
                + "'" + this.kendaraan + "'"
                + ")";

            this.idKurir = DBHelper.insertQueryGetId(sql);

        } else {
            // UPDATE
            String sql = "UPDATE kurir SET "
                + "nama = '" + this.nama + "', "
                + "no_telepon = '" + this.noTelepon + "', "
                + "kendaraan = '" + this.kendaraan + "' "
                + "WHERE id_kurir = " + this.idKurir;

            DBHelper.executeQuery(sql);
        }
    }

    // ================= DELETE =================
    public void delete() {
        String sql = "DELETE FROM kurir WHERE id_kurir = " + this.idKurir;
        DBHelper.executeQuery(sql);
    }

    @Override
    public String toString() {
        return this.nama + " - " + this.kendaraan;
    }
}