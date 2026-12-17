package tesrepo;

import java.util.Scanner;
import java.time.LocalDate;

public class Satlantas {
    LocalDate today=LocalDate.now();
    Rakyat []malang = new Rakyat[10];
    
    //Menu Lapis 0
    public String tampilkanMainMenu(Scanner in) {
        System.out.println("========================================");
        System.out.println("          M E N U   U T A M A");
        System.out.println("========================================");
        System.out.println("1. Mulai Tilang");
        System.out.println("2. Login Menu Satpas");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
        String pilihMenu = in.nextLine();
        return pilihMenu;
    }
    //Menu Lapis 1
    public String tampilkanMenu(Scanner in) {
        System.out.println("========================================");
        System.out.println("          M E N U   S A T P A S");
        System.out.println("========================================");
        System.out.println("1. Cek STNK");
        System.out.println("2. Edit STNK");
        System.out.println("3. Lihat Daftar Warga");
        System.out.println("4. Cek Riwayat Denda");
        System.out.println("0. Kembali");
        System.out.print("Pilih: ");
        String pilihMenu = in.nextLine();
        return pilihMenu;
    }
    public void mulaiTilang(Scanner in){
        System.out.println("========================================");
        System.out.println("            G O - T I L A N G           ");
        System.out.println("========================================");
        //nopol sebagai pintu menuju dokumen kelengkapan lain
        System.out.print("Masukkan nomor polisi kendaraan: ");
        String nopol=in.nextLine();
        
        boolean ketemu=false;
        Rakyat pengendara=null;
        //cari data nopol
        for(int i=0;i<malang.length;i++){
            //mencocokkan nopol input dengan getnopol stnk pada stnk indeks iterasi
            if(malang[i] != null && malang[i].getStnk() != null) {
                if(nopol.equalsIgnoreCase(malang[i].getStnk().getNopol())){
                ketemu=true;
                pengendara=malang[i];//sekaligus mengambil pemilik/pengendara
                break;
                }
            }
        }
        if(ketemu==true){
            //print stnk
            pengendara.getStnk().cetakStnk();
            //cek stnk: masa berlaku
            if(!cekMasaBerlakuStnk(pengendara.getStnk())){
                System.out.println(" --Peringatan!--");
                System.out.println("|  STNK Mati    |");
                System.out.println(" ---------------");
                //in.next();
                keputusanTilang(in,pengendara);
            }
            //cek stnk: kesesuaian
            String keputusan;
            boolean isValid = false;
            do {
                System.out.print("Apakah ada ketidaksesuaian STNK lainnya?(y/n): ");
                keputusan=in.next();
                in.nextLine();
                if (keputusan.equalsIgnoreCase("y")){
                    keputusanTilang(in, pengendara);
                    isValid = true;
                }else if (keputusan.equalsIgnoreCase("n")) {
                    System.out.println("STNK selesai dicek!!");
                    isValid = true;
                }else {
                    System.out.println("Pilihan Invalid.");
                }
            } while (!isValid);

            //cek sim
            if(pengendara.getSim()!=null){//defend bila null maka tidak tercetak
                pengendara.getSim().getSim();
                if(!cekMasaBerlakuSim(pengendara.getSim())){
                    System.out.println(" --Peringatan!--");
                    System.out.println("|  SIM Mati    |");
                    System.out.println(" ---------------");
                    keputusanTilang(in,pengendara);
                }
                //cek ketidak sesuaian sim
                isValid = false;
                do {
                    System.out.print("Apakah ada ketidaksesuaian SIM Lainnya?(y/n): ");
                    keputusan=in.next();
                    in.nextLine();
                    if (keputusan.equalsIgnoreCase("y")){
                        keputusanTilang(in, pengendara);
                        isValid = true;
                    }else if (keputusan.equalsIgnoreCase("n")){
                        System.out.println("SIM selesai dicek!!");
                        isValid = true;
                    }else {
                        System.out.println("Pilihan Invalid.");
                    }
                } while (!isValid);
            } else {
                System.out.println("Pengendara tidak memiliki sim!");
                keputusanTilang(in, pengendara);
            }
            System.out.println("===============================");
            System.out.println("    Proses tilang selesai!");
            System.out.println("===============================");
        } else {
            System.out.println("Nopol tidak terdaftar di Satlantas POLRI");
        }
        System.out.print("Tekan Enter untuk lanjut...");
        in.nextLine();
    }
    
    //Menu Lapis 2
     public void cekStnk(Scanner in) {
        System.out.println("========================================");
        System.out.println("           C E K   S T N K              ");
        System.out.println("========================================");
        System.out.print("Masukkan nopol: ");
        String cekNopol = in.nextLine();
        System.out.print("Masukkan jenis kendaraan: ");
        String cekJenis = in.nextLine();

        boolean valid = false;
        int indeks=0; //untuk menandai indeks mana dari array yang akan dipakai selanjutnya
        Stnk cek=null;
        for (int i = 0; i < malang.length; i++) {
            if (malang[i] != null && malang[i].getStnk() != null
                    && malang[i].getStnk().getNopol().equalsIgnoreCase(cekNopol)
                    && malang[i].getStnk().getJenis().equalsIgnoreCase(cekJenis)) {
                valid = true;
                indeks=i; 
                cek = malang[i].getStnk();
                break;
            }
        }
        //pengecekan kesesuaian data dengan pusat
        if (valid) {
            System.out.println("Data valid, kendaraan terdaftar!");
            System.out.println("Menampilkan STNK..");
            cek.cetakStnk();
            //pengecekan masa aktif stnk
            boolean cekBerlaku = cekMasaBerlakuStnk(cek);
            if (cekBerlaku) {
                System.out.println("STNK masih berlaku! ");
            } else {
                System.out.println("STNK tidak berlaku");
            }
        } else {
            System.out.println("Data tidak sesuai atau tidak ada! lakukan penerbitan STNK atau coba lagi!");
        }
        System.out.print("Tekan Enter untuk lanjut...");
        in.nextLine();
    }
     
     public void editStnk(Scanner in) {
        String pilihEdit;
        do {
            System.out.println("========================================");
            System.out.println("       K A N T O R   S A T P A S       ");
            System.out.println("========================================");
            System.out.println("1. Perpanjangan STNK");
            System.out.println("2. Terbitkan STNK baru");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            pilihEdit = in.nextLine();

            switch (pilihEdit) {
                case "1":
                    tampilkanStnk();
                    perpanjanganStnk(in);
                    break;
                case "2":
                    tambahStnk(in);
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Input tidak valid.");
            }
        } while (!pilihEdit.equals("0"));
    }
    public void perpanjanganStnk(Scanner in) {
        System.out.print("Pilih nomor data yang ingin diperpanjang: ");
        int teksUbah = in.nextInt();
        in.nextLine();
        int pilihanUbah = teksUbah;
        //pencocokan data dengan input
        //cek keberadaan data
        if (pilihanUbah < 1 || pilihanUbah > malang.length
                || malang[pilihanUbah - 1] == null
                || malang[pilihanUbah - 1].getStnk() == null) {
            System.out.println("Nomor data tidak valid.");
        }else {
            Stnk target = malang[pilihanUbah - 1].getStnk();//sebelumnya masih pakai Datas
            
            //pembayaran biaya perpanjangan
            System.out.println("Biaya perpanjangan: ");
            System.out.println("Cetak STNK baru: Rp 100.000");
            System.out.println("Cetak plat baru: Rp 60.000");
            boolean sudahBayar=false,pilihanValid=false;
            do {
            System.out.print("Sudah dibayar? (y/n): ");
            String pilihan=in.next();
            in.nextLine();
                switch (pilihan) {
                    case "y":
                        pilihanValid = true;

                        System.out.print("Nopol baru: ");
                        String nopolBaru = in.nextLine();

                        boolean sudahAda = false;
                        for (int i = 0; i < malang.length; i++) {
                            if (malang[i] != null && malang[i].getStnk() != null
                                    && malang[i].getStnk().getNopol().equalsIgnoreCase(nopolBaru)) {
                                sudahAda = true;
                            }
                        }
                        if (nopolBaru.equals("")) {
                            System.out.println("Nopol tidak boleh kosong!");
                        } else if (sudahAda) {
                            System.out.println("Nopol sudah terdaftar!");
                        } else {
                            target.setNopol(nopolBaru);
                            target.setMasaBerlaku();//reset masa berlaku stnk tambah 5 tahun
                            //target.setJenis(jenisBaru);
                            System.out.println("Data berhasil diubah!");
                        }
                        break;
                    case "n":
                        pilihanValid = true;
                        break;
                    default:
                        System.out.println("pilihan invalid");
                }
            } while (!pilihanValid);
        }
    }
    public void tambahStnk(Scanner in) {
        System.out.println("========================================");
        System.out.println("    P E N E R B I T A N   S T N K");
        System.out.println("========================================");
        //INPUT IDENTITAS PEMILIK 
        System.out.print("Masukkan nama pemilik kendaraan: ");
        String nama = in.nextLine();
        System.out.print("Masukkan NIK pemilik kendaraan: ");
        int nik = in.nextInt();
        in.nextLine();
        
        boolean ketemu=false;
        Rakyat pemilik=null;
        for(int i=0;i<malang.length;i++){
            //mencocokkan nik dan nama input dengan array rakyat malang indeks iterasi
            if(malang[i]!=null){
                if(nama.equalsIgnoreCase(malang[i].getNama())&&nik==malang[i].getNik()){
                ketemu=true;
                pemilik=malang[i];//sekaligus mengambil pemilik/pengendara
                break;
                }
            }
        }
        if(!ketemu){
            System.out.println("Identitas tujuan tidak ditemukan/terdaftar!");
        }
        else if (pemilik.getStnk() != null) {
            System.out.println("Pemilik sudah punya STNK!");
        }
        else {
            System.out.print("Nopol: ");
            String nopolBaru = in.nextLine();
            System.out.print("Jenis kendaraan: ");
            String jenisBaru = in.nextLine();
            System.out.print("TAHUN: ");
            int tahun = in.nextInt();
            System.out.print("BULAN: ");
            int bulan = in.nextInt();
            System.out.print("TANGGAL: ");
            int tgl = in.nextInt();
            in.nextLine();
            LocalDate set=LocalDate.of(tahun, bulan, tgl);
            
            //pengecekan nopoll sudah ada
            boolean sudahAda = false;
            for(int i=0;i<malang.length;i++) {
                if (malang[i] != null && malang[i].getStnk() != null
                        && malang[i].getStnk().getNopol().equalsIgnoreCase(nopolBaru)) {
                    sudahAda = true;
                }
            }
            if (nopolBaru.equals("") || jenisBaru.equals("")) {
                System.out.println("Nopol dan jenis tidak boleh kosong!");
            } 
            else if (sudahAda) {
                System.out.println("Nopol sudah terdaftar!");
            } 
            else {
                pemilik.buatStnk(nopolBaru, jenisBaru, set);
                System.out.println("Data berhasil ditambahkan!");
            }
        }
    }
    public void tampilkanDaftarWarga(Scanner in, String pilihanMenu) {
        System.out.println("========================================");
        System.out.println("        D A F T A R   W A R G A");
        System.out.println("========================================");
        for(int i=0;i<malang.length;i++){
            if(malang[i]!=null){//defend kalau rakyat masih null
                //if(malang[i].getStnk()!=null)//defend kalau rakyat tidak punya stnk(gtw gunanya kapan)
                    System.out.println((i + 1) + ". " + malang[i].getNama()
                            + " | NIK: " + malang[i].getNik()
                            + " | TNKB: " + (malang[i].getStnk() != null ? malang[i].getStnk().getNopol() : "-")
                            + " | SIM: " + (malang[i].getSim() != null ? "ada" : "-"));
            }
        }
        if (pilihanMenu.equals("3")) {
            System.out.print("Tekan Enter untuk lanjut...");
            in.nextLine();
        }
    }
    
    public void tampilkanStnk() {
        System.out.println("========================================");
        System.out.println("         D A F T A R   S T N K");
        System.out.println("========================================");
        for (int i = 0; i < malang.length; i++) {
            if (malang[i] != null && malang[i].getStnk() != null) {
                System.out.println((i + 1) + ". Nopol :" + malang[i].getStnk().getNopol());
            }
        }
    }
    
    public void cekRiwayatDenda(Scanner in) {
        System.out.println("========================================");
        System.out.println("       R I W A Y A T   D E N D A");
        System.out.println("========================================");
        for (int i = 0; i < malang.length; i++) {
            if (malang[i] != null) {
                System.out.println((i + 1) + ". " + malang[i].getNama());
            }
        }
        System.out.print("Pilih nomor riwayat denda yang ingin dilihat: ");
        int pilihNama = in.nextInt();
        in.nextLine();
        malang[pilihNama - 1].printDenda();
        System.out.print("Tekan Enter untuk lanjut...");
        in.nextLine();
    }
    
    //background components
    public void keputusanTilang(Scanner in, Rakyat a){
        //apakah ditilang ata tidak
        boolean isValid = false;
        String keputusan;
        do {
            System.out.print("Apakah akan ditilang?(y/n): ");
            keputusan=in.next();
            in.nextLine();

            if (keputusan.equalsIgnoreCase("y")){
                //jika denda sudah 10, maka harus bayar dulu
                if (a.cekJumlahDenda()){
                    System.out.println("denda max");
                    a.bayarDendaAkumulasi(in);
                }
                System.out.println("Menambahkan denda pelanggaran...");
                System.out.print("Beri catatan pelanggaran: ");
                String pelanggaran=in.nextLine();
                System.out.print("Tambahkan nominal denda pelanggaran: ");
                double denda=in.nextDouble();
                in.nextLine();
                //menambahkan denda
                a.tambahDenda(pelanggaran,denda);
                isValid = true;
            }else if (keputusan.equalsIgnoreCase("n")){
                System.out.println("Target dimaafkan");
                isValid = true;
            } else {
                System.out.println("Pilihan Invalid.");
            }
        } while (!isValid);
    }
    //login verification satpas
    private final String usnSatpas="polisibaik";
    private final int pinSatpas=123;
    public boolean loginSatpas(Scanner in){
        System.out.print("Username : ");
        String loginUsn = in.next();
        System.out.print("Pin : ");
        int loginPin = in.nextInt();
        in.nextLine();
        if (loginUsn.equals(this.usnSatpas)&&loginPin==this.pinSatpas){
            System.out.println("Login berhasil!");
            return true;
        }else{
            System.out.println("Username atau pin salah!");
            return false;
        }
    }
    //cek masa berlaku
    public boolean cekMasaBerlakuStnk(Stnk tes){
        LocalDate tglExp=tes.getMasaBerlaku();
        if(!tglExp.isBefore(LocalDate.now())){
            return true;
        }return false;
    }
    public boolean cekMasaBerlakuSim(Sim tes){
        LocalDate tglExp=tes.getMasaBerlaku();
        if(!tglExp.isBefore(LocalDate.now())){
            return true;
        }return false;
    }
    //load data awal
    public void muatDummy(){
        
        malang[0]= new Rakyat("hisyam",123123);
        malang[0].buatStnk("N1234AL", "Beat",LocalDate.of(2025, 12, 25));
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[0].tambahDenda("ganteng", 1000000);
        malang[1]= new Rakyat("fadel",123321);
        malang[1].buatStnk("N5678AD", "Vario",LocalDate.of(2027, 12, 25));
        malang[1].buatSim("C", LocalDate.of(2030, 1, 1));
        malang[2]= new Rakyat("ren",121212);
        malang[2].buatStnk("N0987AU", "Fazzio",LocalDate.of(2027, 12, 25));
        malang[3] = new Rakyat("budi", 111222);
    }
}
