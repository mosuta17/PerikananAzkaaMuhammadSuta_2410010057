package perikananazkaamuhammadsuta_2410010057;
import crud.LogicCrud;

public class PerikananAzkaaMuhammadSuta_2410010057 {

  
   public static void main(String[] args) {
    LogicCrud crud = new LogicCrud();
    
    
    
    
//========SIMPAN========
//=====simpanuser=====
    //crud.simpanuser("Azkaa", "azkaa", "171717", "admin");
    //crud.simpanuser("Jaya", "jaya", "12345", "karyawan");
//=====simpankolam=====
    //crud.simpankolam("Kolam A - Nila Bioflok");
    //crud.simpankolam("Kolam B - Nila Bioflok");
//=====simpanharga=====
// Format tanggal: Tahun-Bulan-Tanggal (YYYY-MM-DD)
    //crud.simpanharga(35000, "2026-11-04");
//=====simpanstok=====
// Parameter: (id_kolam, jumlah_ikan, tanggal_update)
// Contoh: Memasukkan 1000 ekor ikan ke Kolam dengan id_kolam = 1
    //crud.simpanstok(1, 1000, "2026-11-04 10:00:00");
//=====simpankematian=====
// Parameter: (id_kolam, jumlah_ikan_mati, tanggal)
// Contoh: Melaporkan ada 5 ekor ikan mati di Kolam dengan id_kolam = 1
    //crud.simpankematian(1, 5, "2026-11-04 14:00:00");
//=====simpantransaksi=====
// Parameter: (id_users, id_stok, id_harga, id_kolam, tanggal, jumlah_kg, harga, total)
// Contoh: Transaksi penjualan 10 kg ikan dengan harga Rp35.000 (Total Rp350.000)
    //crud.simpantransaksi(1, 1, 1, 1, "2026-11-04 15:30:00", 10.0, 35000.0, 350000.0);
    
//========EDIT========
//=====edituser=====
    //crud.edituser(1, "Azkaa M. Suta", "azkaa", "171717", "admin");
//=====editkolam=====
    //crud.editkolam(1, "Kolam A1 - Nila Bioflok");
//=====editharga=====
    //crud.editharga(1, 36000.0, "2026-11-05");
//=====editstok=====
    //crud.editstok(1, 1, 950, "2026-11-05 08:00:00");
//=====editkematian=====
    //crud.editkematian(1, 1, 3, "2026-11-05 09:00:00");
//=====edittransaksi=====
    //crud.edittransaksi(1, 1, 1, 1, 1, "2026-11-05 10:00:00", 5.0, 36000.0, 180000.0);

//========DELETE========
//=====hapususer=====
    //crud.hapususer(2);
//=====hapuskolam=====
    //crud.hapuskolam(2);
//=====hapusharga=====
    //crud.hapusharga(1);
//=====hapusstok=====
    //crud.hapusstok(1);
//=====hapuskematian=====
    //crud.hapuskematian(1);
//=====hapustransaksi=====
    //crud.hapustransaksi(1);
   }
}
