package crud;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LogicCrud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String urldb = "jdbc:mysql://localhost/perikanan_2410010057";

    public LogicCrud() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(urldb, user, pass);
            System.out.println("Berhasil dikoneksikan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal Dikoneksikan...");
        }
    }

    // ==================== HELPER HARGA TERKINI & STOK (1 IKAN = 1 KG) ====================
    public double getHargaTerkini() {
        double harga = 0;
        try {
            String sql = "SELECT harga_perkg FROM harga_ikan ORDER BY tanggal_berlaku DESC, id_harga DESC LIMIT 1";
            PreparedStatement ps = this.koneksi.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                harga = rs.getDouble("harga_perkg");
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return harga;
    }

    public int getIdHargaTerkini() {
        int idHarga = 0;
        try {
            String sql = "SELECT id_harga FROM harga_ikan ORDER BY tanggal_berlaku DESC, id_harga DESC LIMIT 1";
            PreparedStatement ps = this.koneksi.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idHarga = rs.getInt("id_harga");
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return idHarga;
    }

    private int konversiKgKeEkor(double jumlahKg) {
        return (int) Math.round(jumlahKg);
    }

    private void ubahStokByIdStok(int idStok, int selisihEkor) {
        try {
            String sql = "UPDATE stok_ikan SET jumlah_ikan = jumlah_ikan + ?, tanggal_update = NOW() WHERE id_stok = ?";
            PreparedStatement ps = this.koneksi.prepareStatement(sql);
            ps.setInt(1, selisihEkor);
            ps.setInt(2, idStok);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void ubahStokByIdKolam(int idKolam, int selisihEkor) {
        try {
            String sql = "UPDATE stok_ikan SET jumlah_ikan = jumlah_ikan + ?, tanggal_update = NOW() WHERE id_kolam = ?";
            PreparedStatement ps = this.koneksi.prepareStatement(sql);
            ps.setInt(1, selisihEkor);
            ps.setInt(2, idKolam);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ==================== SIMPAN (CREATE) ====================
    public void simpanuser(String nm, String usr, String pw, String rl) {
        try {
            String sqlsimpan = "INSERT INTO users (nama, username, password, role) VALUES (?, ?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, nm);
            simpan.setString(2, usr);
            simpan.setString(3, pw);
            simpan.setString(4, rl);

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data user berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data gagal disimpan coy!");
        }
    }

    public void simpankolam(String namaKolam) {
        try {
            String sqlsimpan = "INSERT INTO kolam (nama_kolam) VALUES (?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, namaKolam);

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kolam berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kolam gagal disimpan coy!");
        }
    }

    public void simpanharga(double hargaPerKg, String tanggalBerlaku) {
        try {
            String sqlsimpan = "INSERT INTO harga_ikan (harga_perkg, tanggal_berlaku) VALUES (?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setDouble(1, hargaPerKg);
            simpan.setString(2, tanggalBerlaku);

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data harga ikan berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data harga ikan gagal disimpan coy!");
        }
    }

    public void simpanstok(int idKolam, int jumlahIkan, String tanggalUpdate) {
        try {
            String sqlsimpan = "INSERT INTO stok_ikan (id_kolam, jumlah_ikan, tanggal_update) VALUES (?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idKolam);
            simpan.setInt(2, jumlahIkan);
            simpan.setString(3, tanggalUpdate);

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data stok ikan berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data stok ikan gagal disimpan coy!");
        }
    }

    public void simpankematian(int idKolam, int jumlahIkanMati, String tanggal) {
        try {
            String sqlsimpan = "INSERT INTO kematian_ikan (id_kolam, jumlah_ikan, tanggal) VALUES (?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idKolam);
            simpan.setInt(2, jumlahIkanMati);
            simpan.setString(3, tanggal);

            simpan.executeUpdate();
            ubahStokByIdKolam(idKolam, -jumlahIkanMati);
            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil disimpan & stok diperbarui!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal disimpan coy!");
        }
    }

    public void simpantransaksi(int idUsers, int idStok, int idHarga, int idKolam, String tanggal, double jumlahKg, double harga, double total) {
        try {
            int hargaIdFix = (idHarga > 0) ? idHarga : getIdHargaTerkini();
            double hargaFix = (harga > 0) ? harga : getHargaTerkini();
            double totalFix = (total > 0) ? total : (jumlahKg * hargaFix);

            String sqlsimpan = "INSERT INTO transaksi (id_users, id_stok, id_harga, id_kolam, tanggal, jumlah_kg, harga, total)"
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idUsers);
            simpan.setInt(2, idStok);
            simpan.setInt(3, hargaIdFix);
            simpan.setInt(4, idKolam);
            simpan.setString(5, tanggal);
            simpan.setDouble(6, jumlahKg);
            simpan.setDouble(7, hargaFix);
            simpan.setDouble(8, totalFix);

            simpan.executeUpdate();
            ubahStokByIdStok(idStok, -konversiKgKeEkor(jumlahKg));
            JOptionPane.showMessageDialog(null, "Data transaksi berhasil disimpan & stok berkurang!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal disimpan coy!");
        }
    }

    // ==================== EDIT (UPDATE) ====================
    public void edituser(int idUsers, String nm, String usr, String pw, String rl) {
        try {
            String sqledit = "UPDATE users SET nama = ?, username = ?, password = ?, role = ? WHERE id_users = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setString(1, nm);
            ubah.setString(2, usr);
            ubah.setString(3, pw);
            ubah.setString(4, rl);
            ubah.setInt(5, idUsers);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data user berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data user gagal diubah coy!");
        }
    }

    public void editkolam(int idKolam, String namaKolam) {
        try {
            String sqledit = "UPDATE kolam SET nama_kolam = ? WHERE id_kolam = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setString(1, namaKolam);
            ubah.setInt(2, idKolam);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kolam berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kolam gagal diubah coy!");
        }
    }

    public void editharga(int idHarga, double hargaPerKg, String tanggalBerlaku) {
        try {
            String sqledit = "UPDATE harga_ikan SET harga_perkg = ?, tanggal_berlaku = ? WHERE id_harga = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setDouble(1, hargaPerKg);
            ubah.setString(2, tanggalBerlaku);
            ubah.setInt(3, idHarga);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data harga ikan berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data harga ikan gagal diubah coy!");
        }
    }

    public void editstok(int idStok, int idKolam, int jumlahIkan, String tanggalUpdate) {
        try {
            String sqledit = "UPDATE stok_ikan SET id_kolam = ?, jumlah_ikan = ?, tanggal_update = ? WHERE id_stok = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idKolam);
            ubah.setInt(2, jumlahIkan);
            ubah.setString(3, tanggalUpdate);
            ubah.setInt(4, idStok);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data stok ikan berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data stok ikan gagal diubah coy!");
        }
    }

    public void editkematian(int idKematian, int idKolam, int jumlahIkanMati, String tanggal) {
        try {
            int idKolamLama = 0;
            int jumlahLama = 0;
            String sqlLama = "SELECT id_kolam, jumlah_ikan FROM kematian_ikan WHERE id_kematian = ?";
            PreparedStatement psLama = this.koneksi.prepareStatement(sqlLama);
            psLama.setInt(1, idKematian);
            ResultSet rsLama = psLama.executeQuery();
            if (rsLama.next()) {
                idKolamLama = rsLama.getInt("id_kolam");
                jumlahLama = rsLama.getInt("jumlah_ikan");
            }
            rsLama.close();
            psLama.close();

            String sqledit = "UPDATE kematian_ikan SET id_kolam = ?, jumlah_ikan = ?, tanggal = ? WHERE id_kematian = ?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idKolam);
            ubah.setInt(2, jumlahIkanMati);
            ubah.setString(3, tanggal);
            ubah.setInt(4, idKematian);
            ubah.executeUpdate();
            ubah.close();

            if (idKolamLama > 0) {
                ubahStokByIdKolam(idKolamLama, jumlahLama);
            }
            ubahStokByIdKolam(idKolam, -jumlahIkanMati);

            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil diubah & stok disesuaikan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal diubah coy!");
        }
    }

    public void edittransaksi(int idTransaksi, int idUsers, int idStok, int idHarga, int idKolam, String tanggal, double jumlahKg, double harga, double total) {
        try {
            int idStokLama = 0;
            double jumlahKgLama = 0;
            String sqlLama = "SELECT id_stok, jumlah_kg FROM transaksi WHERE id_transaksi = ?";
            PreparedStatement psLama = this.koneksi.prepareStatement(sqlLama);
            psLama.setInt(1, idTransaksi);
            ResultSet rsLama = psLama.executeQuery();
            if (rsLama.next()) {
                idStokLama = rsLama.getInt("id_stok");
                jumlahKgLama = rsLama.getDouble("jumlah_kg");
            }
            rsLama.close();
            psLama.close();

            int hargaIdFix = (idHarga > 0) ? idHarga : getIdHargaTerkini();
            double hargaFix = (harga > 0) ? harga : getHargaTerkini();
            double totalFix = (total > 0) ? total : (jumlahKg * hargaFix);

            String sqledit = "UPDATE transaksi SET id_users = ?, id_stok = ?, id_harga = ?, id_kolam = ?, tanggal = ?, jumlah_kg = ?, harga = ?, total = ? WHERE id_transaksi = ?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idUsers);
            ubah.setInt(2, idStok);
            ubah.setInt(3, hargaIdFix);
            ubah.setInt(4, idKolam);
            ubah.setString(5, tanggal);
            ubah.setDouble(6, jumlahKg);
            ubah.setDouble(7, hargaFix);
            ubah.setDouble(8, totalFix);
            ubah.setInt(9, idTransaksi);
            ubah.executeUpdate();
            ubah.close();

            if (idStokLama > 0) {
                ubahStokByIdStok(idStokLama, konversiKgKeEkor(jumlahKgLama));
            }
            ubahStokByIdStok(idStok, -konversiKgKeEkor(jumlahKg));

            JOptionPane.showMessageDialog(null, "Data transaksi berhasil diubah & stok disesuaikan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal diubah coy!");
        }
    }

    // ==================== DELETE ====================
    public void hapususer(int idUsers) {
        try {
            String sqlhapus = "DELETE FROM users WHERE id_users = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idUsers);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data user berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data user gagal dihapus coy!");
        }
    }

    public void hapuskolam(int idKolam) {
        try {
            String sqlhapus = "DELETE FROM kolam WHERE id_kolam = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idKolam);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kolam berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kolam gagal dihapus coy!");
        }
    }

    public void hapusharga(int idHarga) {
        try {
            String sqlhapus = "DELETE FROM harga_ikan WHERE id_harga = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idHarga);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data harga ikan berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data harga ikan gagal dihapus coy!");
        }
    }

    public void hapusstok(int idStok) {
        try {
            String sqlhapus = "DELETE FROM stok_ikan WHERE id_stok = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idStok);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data stok ikan berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data stok ikan gagal dihapus coy!");
        }
    }

    public void hapuskematian(int idKematian) {
        try {
            int idKolamLama = 0;
            int jumlahLama = 0;
            String sqlLama = "SELECT id_kolam, jumlah_ikan FROM kematian_ikan WHERE id_kematian = ?";
            PreparedStatement psLama = this.koneksi.prepareStatement(sqlLama);
            psLama.setInt(1, idKematian);
            ResultSet rsLama = psLama.executeQuery();
            if (rsLama.next()) {
                idKolamLama = rsLama.getInt("id_kolam");
                jumlahLama = rsLama.getInt("jumlah_ikan");
            }
            rsLama.close();
            psLama.close();

            String sqlhapus = "DELETE FROM kematian_ikan WHERE id_kematian = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idKematian);
            hapus.executeUpdate();
            hapus.close();

            if (idKolamLama > 0) {
                ubahStokByIdKolam(idKolamLama, jumlahLama);
            }

            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil dihapus & stok dikembalikan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal dihapus coy!");
        }
    }

    public void hapustransaksi(int idTransaksi) {
        try {
            int idStokLama = 0;
            double jumlahKgLama = 0;
            String sqlLama = "SELECT id_stok, jumlah_kg FROM transaksi WHERE id_transaksi = ?";
            PreparedStatement psLama = this.koneksi.prepareStatement(sqlLama);
            psLama.setInt(1, idTransaksi);
            ResultSet rsLama = psLama.executeQuery();
            if (rsLama.next()) {
                idStokLama = rsLama.getInt("id_stok");
                jumlahKgLama = rsLama.getDouble("jumlah_kg");
            }
            rsLama.close();
            psLama.close();

            String sqlhapus = "DELETE FROM transaksi WHERE id_transaksi = ?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idTransaksi);
            hapus.executeUpdate();
            hapus.close();

            if (idStokLama > 0) {
                ubahStokByIdStok(idStokLama, konversiKgKeEkor(jumlahKgLama));
            }

            JOptionPane.showMessageDialog(null, "Data transaksi berhasil dihapus & stok dikembalikan!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal dihapus coy!");
        }
    }

    // ==================== READ / TAMPIL DATA ====================
    public void tampilKolam(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kolam");
        model.addColumn("Nama Kolam");

        try {
            String sqltampil = "SELECT * FROM kolam ORDER BY id_kolam ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_kolam"),
                    hasil.getString("nama_kolam")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data kolam!");
        }
    }

    public void tampilHarga(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Harga");
        model.addColumn("Harga per Kg");
        model.addColumn("Tanggal Berlaku");

        try {
            String sqltampil = "SELECT * FROM harga_ikan ORDER BY id_harga ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_harga"),
                    hasil.getDouble("harga_perkg"),
                    hasil.getString("tanggal_berlaku")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data harga ikan!");
        }
    }

    public void tampilUser(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID User");
        model.addColumn("Nama");
        model.addColumn("Username");
        model.addColumn("Password");
        model.addColumn("Role");

        try {
            String sqltampil = "SELECT * FROM users ORDER BY id_users ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_users"),
                    hasil.getString("nama"),
                    hasil.getString("username"),
                    hasil.getString("password"),
                    hasil.getString("role")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data user!");
        }
    }

    public void isiComboKolam(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            String sqlkolam = "SELECT id_kolam, nama_kolam FROM kolam ORDER BY id_kolam ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqlkolam);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                String item = hasil.getInt("id_kolam") + " - " + hasil.getString("nama_kolam");
                combo.addItem(item);
            }

            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal memuat daftar kolam!");
        }
    }

    public void tampilStok(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Stok");
        model.addColumn("ID Kolam");
        model.addColumn("Nama Kolam");
        model.addColumn("Jumlah Ikan");
        model.addColumn("Tanggal Update");

        try {
            String sqltampil = "SELECT stok_ikan.id_stok, stok_ikan.id_kolam, kolam.nama_kolam, "
                    + "stok_ikan.jumlah_ikan, stok_ikan.tanggal_update "
                    + "FROM stok_ikan "
                    + "LEFT JOIN kolam ON stok_ikan.id_kolam = kolam.id_kolam "
                    + "ORDER BY stok_ikan.id_stok ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_stok"),
                    hasil.getInt("id_kolam"),
                    hasil.getString("nama_kolam"),
                    hasil.getInt("jumlah_ikan"),
                    hasil.getString("tanggal_update")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data stok ikan!");
        }
    }

    public void tampilKematian(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Kematian");
        model.addColumn("ID Kolam");
        model.addColumn("Nama Kolam");
        model.addColumn("Jumlah Ikan Mati");
        model.addColumn("Tanggal");

        try {
            String sqltampil = "SELECT kematian_ikan.id_kematian, kematian_ikan.id_kolam, kolam.nama_kolam, "
                    + "kematian_ikan.jumlah_ikan, kematian_ikan.tanggal "
                    + "FROM kematian_ikan "
                    + "LEFT JOIN kolam ON kematian_ikan.id_kolam = kolam.id_kolam "
                    + "ORDER BY kematian_ikan.id_kematian ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_kematian"),
                    hasil.getInt("id_kolam"),
                    hasil.getString("nama_kolam"),
                    hasil.getInt("jumlah_ikan"),
                    hasil.getString("tanggal")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data kematian ikan!");
        }
    }

    public void isiComboStok(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            String sqlstok = "SELECT id_stok, id_kolam, jumlah_ikan FROM stok_ikan ORDER BY id_stok ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqlstok);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                String item = hasil.getInt("id_stok") + " - Kolam " + hasil.getInt("id_kolam") + " (" + hasil.getInt("jumlah_ikan") + " ekor)";
                combo.addItem(item);
            }

            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal memuat daftar stok!");
        }
    }

    public void tampilTransaksi(JTable tabel) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Transaksi");
        model.addColumn("ID User");
        model.addColumn("ID Stok");
        model.addColumn("ID Harga");
        model.addColumn("ID Kolam");
        model.addColumn("Tanggal");
        model.addColumn("Jumlah (Kg)");
        model.addColumn("Harga");
        model.addColumn("Total");

        try {
            String sqltampil = "SELECT * FROM transaksi ORDER BY id_transaksi ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("id_transaksi"),
                    hasil.getInt("id_users"),
                    hasil.getInt("id_stok"),
                    hasil.getInt("id_harga"),
                    hasil.getInt("id_kolam"),
                    hasil.getString("tanggal"),
                    hasil.getDouble("jumlah_kg"),
                    hasil.getDouble("harga"),
                    hasil.getDouble("total")
                });
            }

            tabel.setModel(model);
            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal menampilkan data transaksi!");
        }
    }

    // ==================== LOGIN ====================
    public String cekLogin(String username, String password) {
        String role = "";
        try {
            String sqllogin = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqllogin);
            ambil.setString(1, username);
            ambil.setString(2, password);

            ResultSet hasil = ambil.executeQuery();
            if (hasil.next()) {
                role = hasil.getString("role");
            }

            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal mengecek login!");
        }
        return role;
    }
}