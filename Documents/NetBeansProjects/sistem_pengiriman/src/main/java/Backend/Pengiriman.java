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

public class Pengiriman {

    private int idPengiriman;
    private Paket paket;
    private Kurir kurir;
    private String tanggalKirim;
    private String status;

    public Pengiriman() {
    }

    public Pengiriman(Paket paket, Kurir kurir, String tanggalKirim, String status) {
        this.paket = paket;
        this.kurir = kurir;
        this.tanggalKirim = tanggalKirim;
        this.status = status;
    }

    // ================= GETTER & SETTER =================

    public int getIdPengiriman() {
        return idPengiriman;
    }

    public void setIdPengiriman(int idPengiriman) {
        this.idPengiriman = idPengiriman;
    }

    public Paket getPaket() {
        return paket;
    }

    public void setPaket(Paket paket) {
        this.paket = paket;
    }

    public Kurir getKurir() {
        return kurir;
    }

    public void setKurir(Kurir kurir) {
        this.kurir = kurir;
    }

    public String getTanggalKirim() {
        return tanggalKirim;
    }

    public void setTanggalKirim(String tanggalKirim) {
        this.tanggalKirim = tanggalKirim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ================= GET BY ID =================
    public static Pengiriman getById(int id) {
        Pengiriman pg = null;

        String sql =
            "SELECT pengiriman.*, " +
            "paket.*, pelanggan.*, jenis_layanan.*, " +
            "kurir.* " +
            "FROM pengiriman " +
            "LEFT JOIN paket ON pengiriman.id_paket = paket.id_paket " +
            "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
            "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
            "LEFT JOIN kurir ON pengiriman.id_kurir = kurir.id_kurir " +
            "WHERE pengiriman.id_pengiriman = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs.next()) {
                pg = new Pengiriman();

                pg.setIdPengiriman(rs.getInt("id_pengiriman"));

                // ===== Ambil data Paket =====
                Paket p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));

                Pelanggan pel = new Pelanggan(
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                );
                pel.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setPelanggan(pel);

                JenisLayanan jl = new JenisLayanan(
                    rs.getString("nama"),
                    rs.getString("estimasi"),
                    rs.getDouble("tarif_perkg")
                );
                jl.setIdLayanan(rs.getInt("id_layanan"));
                p.setLayanan(jl);

                p.setDeskripsi(rs.getString("deskripsi"));
                p.setBerat(rs.getDouble("berat"));
                pg.setPaket(p);

                // ===== Ambil data Kurir =====
                Kurir k = new Kurir(
                    rs.getString("nama"),
                    rs.getString("no_telepon"),
                    rs.getString("kendaraan")
                );
                k.setIdKurir(rs.getInt("id_kurir"));
                pg.setKurir(k);

                pg.setTanggalKirim(rs.getString("tanggal_kirim"));
                pg.setStatus(rs.getString("status"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return pg;
    }

    // ================= GET ALL =================
    public static ArrayList<Pengiriman> getAll() {
        ArrayList<Pengiriman> list = new ArrayList<>();

        String sql =
            "SELECT pengiriman.*, paket.*, pelanggan.*, jenis_layanan.*, kurir.* " +
            "FROM pengiriman " +
            "LEFT JOIN paket ON pengiriman.id_paket = paket.id_paket " +
            "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
            "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
            "LEFT JOIN kurir ON pengiriman.id_kurir = kurir.id_kurir " +
            "ORDER BY id_pengiriman ASC";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Pengiriman pg = new Pengiriman();

                pg.setIdPengiriman(rs.getInt("id_pengiriman"));

                // Paket
                Paket p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));
                
                Pelanggan pel = new Pelanggan(
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                );
                pel.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setPelanggan(pel);

                JenisLayanan jl = new JenisLayanan(
                    rs.getString("nama"),
                    rs.getString("estimasi"),
                    rs.getDouble("tarif_perkg")
                );
                jl.setIdLayanan(rs.getInt("id_layanan"));
                p.setLayanan(jl);

                p.setDeskripsi(rs.getString("deskripsi"));
                p.setBerat(rs.getDouble("berat"));

                pg.setPaket(p);

                // Kurir
                Kurir k = new Kurir(
                    rs.getString("nama"),
                    rs.getString("no_telepon"),
                    rs.getString("kendaraan")
                );
                k.setIdKurir(rs.getInt("id_kurir"));
                pg.setKurir(k);

                pg.setTanggalKirim(rs.getString("tanggal_kirim"));
                pg.setStatus(rs.getString("status"));

                list.add(pg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SEARCH =================
    public static ArrayList<Pengiriman> search(String keyword) {
        ArrayList<Pengiriman> list = new ArrayList<>();

        String sql =
            "SELECT pengiriman.*, paket.*, pelanggan.*, jenis_layanan.*, kurir.* " +
            "FROM pengiriman " +
            "LEFT JOIN paket ON pengiriman.id_paket = paket.id_paket " +
            "LEFT JOIN pelanggan ON paket.id_pelanggan = pelanggan.id_pelanggan " +
            "LEFT JOIN jenis_layanan ON paket.id_layanan = jenis_layanan.id_layanan " +
            "LEFT JOIN kurir ON pengiriman.id_kurir = kurir.id_kurir " +
            "WHERE pelanggan.nama LIKE '%" + keyword + "%' " +
            "OR kurir.nama LIKE '%" + keyword + "%' " +
            "OR paket.deskripsi LIKE '%" + keyword + "%' " +
            "OR status LIKE '%" + keyword + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs.next()) {
                Pengiriman pg = new Pengiriman();

                pg.setIdPengiriman(rs.getInt("id_pengiriman"));

                // Paket
                Paket p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));

                Pelanggan pel = new Pelanggan(
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                );
                pel.setIdPelanggan(rs.getInt("id_pelanggan"));
                p.setPelanggan(pel);

                JenisLayanan jl = new JenisLayanan(
                    rs.getString("nama"),
                    rs.getString("estimasi"),
                    rs.getDouble("tarif_perkg")
                );
                jl.setIdLayanan(rs.getInt("id_layanan"));
                p.setLayanan(jl);

                p.setDeskripsi(rs.getString("deskripsi"));
                p.setBerat(rs.getDouble("berat"));

                pg.setPaket(p);

                // Kurir
                Kurir k = new Kurir(
                    rs.getString("nama"),
                    rs.getString("no_telepon"),
                    rs.getString("kendaraan")
                );
                k.setIdKurir(rs.getInt("id_kurir"));
                pg.setKurir(k);

                pg.setTanggalKirim(rs.getString("tanggal_kirim"));
                pg.setStatus(rs.getString("status"));

                list.add(pg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SAVE (INSERT / UPDATE) =================
    public void save() {
        if (this.idPengiriman == 0) {
            // INSERT
            String sql =
                "INSERT INTO pengiriman (id_paket, id_kurir, tanggal_kirim, status) VALUES ("
                + this.paket.getIdPaket() + ", "
                + this.kurir.getIdKurir() + ", "
                + "'" + this.tanggalKirim + "', "
                + "'" + this.status + "')";

            this.idPengiriman = DBHelper.insertQueryGetId(sql);

        } else {
            // UPDATE
            String sql =
                "UPDATE pengiriman SET "
                + "id_paket = " + this.paket.getIdPaket() + ", "
                + "id_kurir = " + this.kurir.getIdKurir() + ", "
                + "tanggal_kirim = '" + this.tanggalKirim + "', "
                + "status = '" + this.status + "' "
                + "WHERE id_pengiriman = " + this.idPengiriman;

            DBHelper.executeQuery(sql);
        }
    }

    // ================= DELETE =================
    public void delete() {
        DBHelper.executeQuery(
            "DELETE FROM pengiriman WHERE id_pengiriman = " + this.idPengiriman
        );
    }
}