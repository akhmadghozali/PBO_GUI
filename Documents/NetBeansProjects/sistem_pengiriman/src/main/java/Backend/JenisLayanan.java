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

public class JenisLayanan {
    private int idLayanan;
    private String nama;
    private String estimasi;
    private double tarifPerKg;

    public JenisLayanan() {
    }

    public JenisLayanan(String nama, String estimasi, double tarifPerKg) {
        this.nama = nama;
        this.estimasi = estimasi;
        this.tarifPerKg = tarifPerKg;
    }

    // ========= Getter & Setter =========
    public int getIdLayanan() {
        return idLayanan;
    }

    public void setIdLayanan(int idLayanan) {
        this.idLayanan = idLayanan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEstimasi() {
        return estimasi;
    }

    public void setEstimasi(String estimasi) {
        this.estimasi = estimasi;
    }

    public double getTarifPerKg() {
        return tarifPerKg;
    }

    public void setTarifPerKg(double tarifPerKg) {
        this.tarifPerKg = tarifPerKg;
    }

    // ========= GET BY ID =========
    public static JenisLayanan getById(int id) {
        JenisLayanan jl = null;

        ResultSet rs = DBHelper.selectQuery(
            "SELECT * FROM jenis_layanan WHERE id_layanan = " + id);

        try {
            if (rs.next()) {
                jl = new JenisLayanan();
                jl.setIdLayanan(rs.getInt("id_layanan"));
                jl.setNama(rs.getString("nama"));
                jl.setEstimasi(rs.getString("estimasi"));
                jl.setTarifPerKg(rs.getDouble("tarif_perkg"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return jl;
    }

    // ========= GET ALL =========
    public static ArrayList<JenisLayanan> getAll() {
        ArrayList<JenisLayanan> list = new ArrayList<>();

        ResultSet rs = DBHelper.selectQuery(
            "SELECT * FROM jenis_layanan ORDER BY id_layanan ASC");

        try {
            while (rs.next()) {
                JenisLayanan jl = new JenisLayanan();
                jl.setIdLayanan(rs.getInt("id_layanan"));
                jl.setNama(rs.getString("nama"));
                jl.setEstimasi(rs.getString("estimasi"));
                jl.setTarifPerKg(rs.getDouble("tarif_perkg"));

                list.add(jl);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ========= SEARCH =========
    public static ArrayList<JenisLayanan> search(String keyword) {
        ArrayList<JenisLayanan> list = new ArrayList<>();

        String sql = "SELECT * FROM jenis_layanan WHERE "
                   + "nama LIKE '%" + keyword + "%' OR "
                   + "estimasi LIKE '%" + keyword + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                JenisLayanan jl = new JenisLayanan();
                jl.setIdLayanan(rs.getInt("id_layanan"));
                jl.setNama(rs.getString("nama"));
                jl.setEstimasi(rs.getString("estimasi"));
                jl.setTarifPerKg(rs.getDouble("tarif_perkg"));

                list.add(jl);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ========= SAVE (INSERT / UPDATE) =========
    public void save() {
        if (this.idLayanan == 0) {
            // INSERT
            String sql = "INSERT INTO jenis_layanan (nama, estimasi, tarif_perkg) VALUES ("
                + "'" + this.nama + "', "
                + "'" + this.estimasi + "', "
                + "" + this.tarifPerKg + ")";

            this.idLayanan = DBHelper.insertQueryGetId(sql);

        } else {
            // UPDATE
            String sql = "UPDATE jenis_layanan SET "
                + "nama = '" + this.nama + "', "
                + "estimasi = '" + this.estimasi + "', "
                + "tarif_perkg = " + this.tarifPerKg + " "
                + "WHERE id_layanan = " + this.idLayanan;

            DBHelper.executeQuery(sql);
        }
    }

    // ========= DELETE =========
    public void delete() {
        String sql = "DELETE FROM jenis_layanan WHERE id_layanan = " + this.idLayanan;
        DBHelper.executeQuery(sql);
    }
    
    public static JenisLayanan getByNama(String nama) {
    JenisLayanan j = new JenisLayanan();
    ResultSet rs = DBHelper.selectQuery("SELECT * FROM jenis_layanan WHERE nama = '" + nama + "'");
    try {
        if (rs.next()) {
            j = new JenisLayanan();
            j.setIdLayanan(rs.getInt("id_layanan"));
            j.setNama(rs.getString("nama"));
            j.setEstimasi(rs.getString("estimasi"));
            j.setTarifPerKg(rs.getDouble("tarif_perkg"));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return j;
}


    @Override
    public String toString() {
        return this.nama + " (" + estimasi + ")";
    }
}
