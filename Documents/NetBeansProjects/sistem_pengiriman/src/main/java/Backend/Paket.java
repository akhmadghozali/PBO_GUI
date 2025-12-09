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

public class Paket {
    private int idPaket;
    private Pelanggan pelanggan;
    private JenisLayanan layanan;
    private String deskripsi;
    private double berat;

    public Paket() {
    }

    public Paket(Pelanggan pelanggan, JenisLayanan layanan, String deskripsi, double berat) {
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        this.deskripsi = deskripsi;
        this.berat = berat;
    }

    // ================= GETTER & SETTER =================

    public int getIdPaket() {
        return idPaket;
    }

    public void setIdPaket(int idPaket) {
        this.idPaket = idPaket;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public JenisLayanan getLayanan() {
        return layanan;
    }

    public void setLayanan(JenisLayanan layanan) {
        this.layanan = layanan;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public double getBerat() {
        return berat;
    }

    public void setBerat(double berat) {
        this.berat = berat;
    }

    // ================= GET BY ID =================
    public static Paket getById(int id) {
        Paket p = null;

        String sql = 
            "SELECT paket.*, pelanggan.*, jenis_layanan.* " +
            "FROM paket " +
            "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
            "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
            "WHERE paket.id_paket = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs.next()) {
                p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));

                // Pelanggan
                Pelanggan pel = new Pelanggan();
                pel.setIdPelanggan(rs.getInt("id_pelanggan"));
                pel.setNama(rs.getString("nama"));
                pel.setAlamat(rs.getString("alamat"));
                pel.setTelepon(rs.getString("telepon"));
                p.setPelanggan(pel);

                // Jenis Layanan
                JenisLayanan jl = new JenisLayanan();
                jl.setIdLayanan(rs.getInt("id_layanan"));
                jl.setNama(rs.getString("nama"));
                jl.setEstimasi(rs.getString("estimasi"));
                jl.setTarifPerKg(rs.getDouble("tarif_perkg"));
                p.setLayanan(jl);

                p.setDeskripsi(rs.getString("deskripsi"));
                p.setBerat(rs.getDouble("berat"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

public static ArrayList<Paket> getAll() {
    ArrayList<Paket> list = new ArrayList<>();

    String sql =
        "SELECT " +
        " paket.*, " +
        " pelanggan.nama AS nama_pelanggan, pelanggan.alamat, pelanggan.telepon, " +
        " jenis_layanan.nama AS nama_layanan, jenis_layanan.estimasi, jenis_layanan.tarif_perkg " +
        "FROM paket " +
        "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
        "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
        "ORDER BY id_paket ASC";

    ResultSet rs = DBHelper.selectQuery(sql);

    try {
        while (rs.next()) {
            Paket p = new Paket();
            p.setIdPaket(rs.getInt("id_paket"));

            Pelanggan pel = new Pelanggan(
                rs.getString("nama_pelanggan"),
                rs.getString("alamat"),
                rs.getString("telepon")
            );
            pel.setIdPelanggan(rs.getInt("id_pelanggan"));
            p.setPelanggan(pel);

            JenisLayanan jl = new JenisLayanan(
                rs.getString("nama_layanan"),
                rs.getString("estimasi"),
                rs.getDouble("tarif_perkg")
            );
            jl.setIdLayanan(rs.getInt("id_layanan"));
            p.setLayanan(jl);

            p.setDeskripsi(rs.getString("deskripsi"));
            p.setBerat(rs.getDouble("berat"));

            list.add(p);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

    // ================= SEARCH =================
    public static ArrayList<Paket> search(String keyword) {
        ArrayList<Paket> list = new ArrayList<>();

        String sql =
            "SELECT paket.*, pelanggan.*, jenis_layanan.* " +
            "FROM paket " +
            "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
            "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
            "WHERE pelanggan.nama LIKE '%" + keyword + "%' " +
            "OR jenis_layanan.nama LIKE '%" + keyword + "%' " +
            "OR deskripsi LIKE '%" + keyword + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Paket p = new Paket();

                p.setIdPaket(rs.getInt("id_paket"));

                Pelanggan pel = new Pelanggan();
                pel.setIdPelanggan(rs.getInt("id_pelanggan"));
                pel.setNama(rs.getString("nama"));
                pel.setAlamat(rs.getString("alamat"));
                pel.setTelepon(rs.getString("telepon"));
                p.setPelanggan(pel);

                JenisLayanan jl = new JenisLayanan();
                jl.setIdLayanan(rs.getInt("id_layanan"));
                jl.setNama(rs.getString("nama"));
                jl.setEstimasi(rs.getString("estimasi"));
                jl.setTarifPerKg(rs.getDouble("tarif_perkg"));
                p.setLayanan(jl);

                p.setDeskripsi(rs.getString("deskripsi"));
                p.setBerat(rs.getDouble("berat"));

                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SAVE (INSERT / UPDATE) =================
    public void save() {
        if (this.idPaket == 0) {
            // INSERT
            String sql =
                "INSERT INTO paket (id_pelanggan, id_layanan, deskripsi, berat) VALUES ("
                + this.pelanggan.getIdPelanggan() + ", "
                + this.layanan.getIdLayanan() + ", "
                + "'" + this.deskripsi + "', "
                + this.berat
                + ")";

            this.idPaket = DBHelper.insertQueryGetId(sql);

        } else {
            // UPDATE
            String sql =
                "UPDATE paket SET "
                + "id_pelanggan = " + this.pelanggan.getIdPelanggan() + ", "
                + "id_layanan = " + this.layanan.getIdLayanan() + ", "
                + "deskripsi = '" + this.deskripsi + "', "
                + "berat = " + this.berat + " "
                + "WHERE id_paket = " + this.idPaket;

            DBHelper.executeQuery(sql);
        }
    }

    // ================= DELETE =================
    public void delete() {
        DBHelper.executeQuery(
            "DELETE FROM paket WHERE id_paket = " + this.idPaket
        );
    }
    @Override
    public String toString() {
        return getDeskripsi() + " - " + getPelanggan().getNama();
    }
}