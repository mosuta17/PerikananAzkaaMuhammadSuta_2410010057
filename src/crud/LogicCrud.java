package crud;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;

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
//==================== Simpan (create) ====================
// Menyimpan satu data user ke tabel users

    public void simpanuser(String nm, String usr, String pw, String rl) {
        try {
            String sqlsimpan = "INSERT INTO users (nama, username, password, role) VALUES (?, ?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, nm); // Mengisi nama
            simpan.setString(2, usr); // Mengisi username
            simpan.setString(3, pw);  // Mengisi password
            simpan.setString(4, rl);  // Mengisi role (masukkan "admin" atau "karyawan")

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data user berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data gagal disimpan coy!");
        }
    }

// Menyimpan satu data kolam ke tabel kolam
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

    // Menyimpan data harga ikan baru ke tabel harga_ikan
    public void simpanharga(double hargaPerKg, String tanggalBerlaku) {
        try {
            String sqlsimpan = "INSERT INTO harga_ikan (harga_perkg, tanggal_berlaku) VALUES (?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setDouble(1, hargaPerKg);
            simpan.setString(2, tanggalBerlaku); // Format tanggal MySQL: "YYYY-MM-DD"

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data harga ikan berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data harga ikan gagal disimpan coy!");
        }
    }

    // Menyimpan data stok ikan ke tabel stok_ikan
    public void simpanstok(int idKolam, int jumlahIkan, String tanggalUpdate) {
        try {
            String sqlsimpan = "INSERT INTO stok_ikan (id_kolam, jumlah_ikan, tanggal_update) VALUES (?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idKolam);
            simpan.setInt(2, jumlahIkan);
            simpan.setString(3, tanggalUpdate); // Format datetime: "YYYY-MM-DD HH:MM:SS" (contoh: "2026-11-04 10:00:00")

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data stok ikan berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data stok ikan gagal disimpan coy!");
        }
    }

    // Menyimpan data kematian ikan ke tabel kematian_ikan
    public void simpankematian(int idKolam, int jumlahIkanMati, String tanggal) {
        try {
            String sqlsimpan = "INSERT INTO kematian_ikan (id_kolam, jumlah_ikan, tanggal) VALUES (?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idKolam);
            simpan.setInt(2, jumlahIkanMati);
            simpan.setString(3, tanggal); // Format datetime: "YYYY-MM-DD HH:MM:SS"

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal disimpan coy!");
        }
    }

    // Menyimpan data transaksi penjualan ke tabel transaksi
    public void simpantransaksi(int idUsers, int idStok, int idHarga, int idKolam, String tanggal, double jumlahKg, double harga, double total) {
        try {
            String sqlsimpan = "INSERT INTO transaksi (id_users, id_stok, id_harga, id_kolam, tanggal, jumlah_kg, harga, total)"
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, idUsers);
            simpan.setInt(2, idStok);
            simpan.setInt(3, idHarga);
            simpan.setInt(4, idKolam);
            simpan.setString(5, tanggal); // Format datetime: "YYYY-MM-DD HH:MM:SS"
            simpan.setDouble(6, jumlahKg);
            simpan.setDouble(7, harga);
            simpan.setDouble(8, total);

            simpan.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data transaksi berhasil disimpan coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal disimpan coy!");
        }
    }

    // ==================== EDIT (UPDATE) ====================
// Mengubah data user berdasarkan id_users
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

// Mengubah nama kolam berdasarkan id_kolam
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

// Mengubah data harga ikan berdasarkan id_harga
    public void editharga(int idHarga, double hargaPerKg, String tanggalBerlaku) {
        try {
            String sqledit = "UPDATE harga_ikan SET harga_perkg = ?, tanggal_berlaku = ? WHERE id_harga = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setDouble(1, hargaPerKg);
            ubah.setString(2, tanggalBerlaku); // Format tanggal MySQL: "YYYY-MM-DD"
            ubah.setInt(3, idHarga);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data harga ikan berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data harga ikan gagal diubah coy!");
        }
    }

// Mengubah data stok ikan berdasarkan id_stok
    public void editstok(int idStok, int idKolam, int jumlahIkan, String tanggalUpdate) {
        try {
            String sqledit = "UPDATE stok_ikan SET id_kolam = ?, jumlah_ikan = ?, tanggal_update = ? WHERE id_stok = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idKolam);
            ubah.setInt(2, jumlahIkan);
            ubah.setString(3, tanggalUpdate); // Format datetime: "YYYY-MM-DD HH:MM:SS"
            ubah.setInt(4, idStok);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data stok ikan berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data stok ikan gagal diubah coy!");
        }
    }

// Mengubah data kematian ikan berdasarkan id_kematian
    public void editkematian(int idKematian, int idKolam, int jumlahIkanMati, String tanggal) {
        try {
            String sqledit = "UPDATE kematian_ikan SET id_kolam = ?, jumlah_ikan = ?, tanggal = ? WHERE id_kematian = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idKolam);
            ubah.setInt(2, jumlahIkanMati);
            ubah.setString(3, tanggal); // Format datetime: "YYYY-MM-DD HH:MM:SS"
            ubah.setInt(4, idKematian);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal diubah coy!");
        }
    }

// Mengubah data transaksi berdasarkan id_transaksi
    public void edittransaksi(int idTransaksi, int idUsers, int idStok, int idHarga, int idKolam, String tanggal, double jumlahKg, double harga, double total) {
        try {
            String sqledit = "UPDATE transaksi SET id_users = ?, id_stok = ?, id_harga = ?, id_kolam = ?, tanggal = ?, jumlah_kg = ?, harga = ?, total = ? WHERE id_transaksi = ?";

            PreparedStatement ubah = this.koneksi.prepareStatement(sqledit);
            ubah.setInt(1, idUsers);
            ubah.setInt(2, idStok);
            ubah.setInt(3, idHarga);
            ubah.setInt(4, idKolam);
            ubah.setString(5, tanggal); // Format datetime: "YYYY-MM-DD HH:MM:SS"
            ubah.setDouble(6, jumlahKg);
            ubah.setDouble(7, harga);
            ubah.setDouble(8, total);
            ubah.setInt(9, idTransaksi);

            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data transaksi berhasil diubah coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal diubah coy!");
        }
    }

// ==================== DELETE ====================
// Menghapus data user berdasarkan id_users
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

// Menghapus data kolam berdasarkan id_kolam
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

// Menghapus data harga ikan berdasarkan id_harga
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

// Menghapus data stok ikan berdasarkan id_stok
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

// Menghapus data kematian ikan berdasarkan id_kematian
    public void hapuskematian(int idKematian) {
        try {
            String sqlhapus = "DELETE FROM kematian_ikan WHERE id_kematian = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idKematian);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data kematian ikan berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data kematian ikan gagal dihapus coy!");
        }
    }

// Menghapus data transaksi berdasarkan id_transaksi
    public void hapustransaksi(int idTransaksi) {
        try {
            String sqlhapus = "DELETE FROM transaksi WHERE id_transaksi = ?";

            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, idTransaksi);

            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data transaksi berhasil dihapus coy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Data transaksi gagal dihapus coy!");
        }
    }

// ==================== READ / TAMPIL DATA ====================
// Menampilkan semua data KOLAM ke komponen Table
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

    // Menampilkan semua data HARGA ikan ke komponen Table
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

// Menampilkan semua data USER ke komponen Table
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

// Mengisi JComboBox dengan format "id_kolam - nama_kolam"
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

// Menampilkan data STOK_IKAN beserta nama_kolam ke Table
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

// Menampilkan data KEMATIAN_IKAN beserta nama_kolam ke Table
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

// Mengisi JComboBox stok dengan format "id_stok - Kolam id_kolam (sisa jumlah_ikan)"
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

// Menampilkan data transaksi ke JTable sesuai kolom asli tabel transaksi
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

    public void isiComboHarga(JComboBox<String> combo) {
        combo.removeAllItems();
        try {
            String sqlharga = "SELECT id_harga, harga_perkg, tanggal_berlaku FROM harga_ikan ORDER BY id_harga ASC";
            PreparedStatement ambil = this.koneksi.prepareStatement(sqlharga);
            ResultSet hasil = ambil.executeQuery();

            while (hasil.next()) {
                String item = hasil.getInt("id_harga") + " - Rp " + hasil.getDouble("harga_perkg") + " (" + hasil.getString("tanggal_berlaku") + ")";
                combo.addItem(item);
            }

            hasil.close();
            ambil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("Gagal memuat daftar harga ikan!");
        }
    }
    
// ==================== LOGIN ====================
// Mengecek username dan password, lalu mengembalikan role ("admin" atau "karyawan")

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
