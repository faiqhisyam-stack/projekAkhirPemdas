package tesrepo;

import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;

public class satlantas {
    LocalDate today=LocalDate.now();
    rakyat []malang = new rakyat[10];
    //master data stnk semua rakyat
    ArrayList<stnk> daftarStnk= new ArrayList<>();
    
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
        System.out.println("3. Lihat Semua");
        System.out.println("4. Catat Tilang");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
        String pilihMenu = in.nextLine();
        return pilihMenu;
    }
    public void mulaiTilang(Scanner in){
        System.out.println("========================================");
        System.out.println("            G O - T I L A N G           ");
        System.out.println("========================================");
        //nopol sebagai pintu menuju dokumen kelengkapan lain
        System.out.println("Masukkan nomor polisi kendaraan:");
        String nopol=in.next();
       // in.next();//stop bablas
        
        boolean ketemu=false;
        rakyat pengendara=null;
        //cari data nopol
        for(int i=0;i<malang.length;i++){
            //mencocokkan nopol input dengan getnopol stnk pada stnk indeks iterasi
            if(malang[i]!=null){
                if(nopol.equalsIgnoreCase(malang[i].getStnk().getNopol())){
                ketemu=true;
                pengendara=malang[i];//sekaligus mengambil pemilik/pengendara
                break;
                }
            }
        }
        
        if(ketemu==true){
            //print stnk
            pengendara.getStnk().getStnk();
            //cek stnk: masa berlaku
            if(!cekMasaBerlakuStnk(pengendara.getStnk())){
                System.out.println(" --Peringatan!--");
                System.out.println("|  STNK Mati    |");
                System.out.println(" ---------------");
                //in.next();
                keputusanTilang(in,pengendara);
            }
            //cek stnk: kesesuaian
            System.out.println("Apakah ada ketidaksesuaian STNK lainnya?(y/n)");
            String keputusan=in.next();
            //in.next();
            if (keputusan.equalsIgnoreCase("y")){
                keputusanTilang(in, pengendara);
            }else{
                System.out.println("STNK selesai dicek!!");
            }
            

            //cek sim
            if(pengendara.getSim()!=null){//defend bila null maka tidak tercetak
                pengendara.getSim().getSim();
                if(!cekMasaBerlakuSim(pengendara.getSim())){
                    System.out.println(" --Peringatan!--");
                    System.out.println("|  SIM Mati    |");
                    System.out.println(" ---------------");
                    in.next();
                    keputusanTilang(in,pengendara);
                }
                //cek ketidak sesuaian sim
                System.out.println("Apakah ada ketidaksesuaian SIM Lainnya?(y/n)");
                keputusan=in.next();
                if (keputusan.equalsIgnoreCase("y")){
                    keputusanTilang(in, pengendara);
                }else{
                    System.out.println("SIM selesai dicek!!");
                }
            }else{
                System.out.println("Pengendara tidak memiliki sim!");
                keputusanTilang(in,pengendara);
                System.out.println("===============================");
                System.out.println("    Proses tilang selesai!"    );
                System.out.println("===============================");
                }
        }else{
            System.out.println("Nopol tidak terdaftar di Satlantas POLRI");
        }
    }
    
    //Menu Lapis 2
     public void cekStnk(Scanner in, stnk[] dataS, int jumlah) {
        System.out.println("========================================");
        System.out.println("           C E K   S T N K");
        System.out.println("========================================");
        System.out.print("Masukkan nopol: ");
        String cekNopol = in.nextLine();
        System.out.print("Masukkan jenis kendaraan: ");
        String cekJenis = in.nextLine();

        boolean valid = false;
        int indeks=0; //untuk menandai indeks mana dari array yang akan dipakai selanjutnya

        for (int i = 0; i < jumlah; i++) {
            if (dataS[i].cocok(cekNopol, cekJenis)) {
                valid = true;
                indeks=i; 
                break;
            }
        }
        //pengecekan kesesuaian data dengan pusat
        if (valid) {
            System.out.println("Data valid, kendaraan aman!");
        } else {
            System.out.println("Data tidak sesuai atau tidak ada!");
        }
        
        //pengecekan masa aktif stnk
        if (!today.isAfter(dataS[indeks].masaberlaku)){
            System.out.println("Masih Berlaku STNK nya");
        }else{
            System.out.println("STNK sudah expired");
        }
        System.out.print("Tekan Enter untuk lanjut...");
        in.nextLine();
    }
     
     public int editStnk(Scanner in, stnk[] dataS, int jumlah) {
        String pilihEdit;
        do {
            System.out.println("========================================");
            System.out.println("    P E N E R B I T A N   S T N K       ");
            System.out.println("========================================");
            System.out.println("1. Perpanjangan STNK");
            System.out.println("2. Terbitkan STNK baru");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            pilihEdit = in.nextLine();

            switch (pilihEdit) {
                case "1":
                    tampilkanStnk(in);
                    perpanjanganStnk(in, dataS, jumlah);
                    break;
                case "2":
                    tambahStnk(in, dataS, jumlah);
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Input tidak valid.");
            }
        } while (!pilihEdit.equals("0"));
        return jumlah;
    }
    public void perpanjanganStnk(Scanner in, stnk[] dataS, int jumlah) {
        System.out.print("Pilih nomor data yang ingin diperpanjang: ");
        int teksUbah = in.nextInt();
        int pilihanUbah = teksUbah;
        //pencocokan data dengan input
        
//        for (int u = 1; u <= malang.length; u++) {
//            if (teksUbah.equals(u + "")) {
//                pilihanUbah = u;
//            }
//        }
        //cek keberadaan data
        if (pilihanUbah == 0) {
            System.out.println("Nomor data tidak valid.");
        }else {
            stnk target = malang[pilihanUbah - 1].getStnk();//sebelumnya masih pakai Datas
            
            //pembayaran biaya perpanjangan
            System.out.println("Biaya perpanjangan: ");
            System.out.println("Cetak STNK baru: Rp 100.000");
            System.out.println("Cetak plat baru: Rp 60.000");
            System.out.println("Sudah dibayar? (y/n)");
            String pilihan=in.next();
            boolean sudahBayar=false,pilihanValid=false;
            do{
           switch(pilihan){
               case "y":
                   pilihanValid=true;
                   target.setMasaBerlaku();//re set masa berlaku stnk tambah 5 tahun
                   
                   System.out.print("Nopol baru: ");
                   String nopolBaru = in.nextLine();
        //            System.out.print("Jenis baru: ");
        //            String jenisBaru = in.nextLine(); perpanjangan tidak mengubah jenis

                    boolean sudahAda = false;
                    for (int i = 0; i < jumlah; i++) {
                        if (malang[i].getStnk().getNopol().equalsIgnoreCase(nopolBaru)) {
                            sudahAda = true;
                        }
                    }
                    if (nopolBaru.equals("") ) {
                        System.out.println("Nopol tidak boleh kosong!");
                    } 
                    else if (sudahAda) {
                        System.out.println("Nopol sudah terdaftar!");
                    } 
                    else {
                        target.setNopol(nopolBaru);
                        //target.setJenis(jenisBaru);
                        System.out.println("Data berhasil diubah!");
                    }
                   break;
               case "n":
                   pilihanValid=true;
                   break;
               default:
                   System.out.println("pilihan invalid");
           }
            }while(!pilihanValid);
            
        }
    }
    public int tambahStnk(Scanner in, stnk[] dataS, int jumlah) {
        System.out.println("========================================");
        System.out.println("    P E N E R B I T A N   S T N K");
        System.out.println("========================================");
        //INPUT IDENTITAS PEMILIK 
        
        if (jumlah == dataS.length) {
            System.out.println("Data penuh!");
        } 
        else {
            System.out.print("Nopol: ");
            String nopolBaru = in.nextLine();
            System.out.print("Jenis kendaraan: ");
            String jenisBaru = in.nextLine();
            System.out.print("TAHUN: ");
            int tahun = in.nextInt();
            System.out.print("BULAN ");
            int bulan = in.nextInt();
            System.out.print("TANGGAL ");
            int tgl = in.nextInt();
            LocalDate set=LocalDate.of(tgl, bulan, tahun);
            
            //pengecekan nopoll sudah ada
            boolean sudahAda = false;
            for (int i = 0; i < jumlah; i++) {
                if (dataS[i].getNopol().equalsIgnoreCase(nopolBaru)) {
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
                dataS[jumlah] = new stnk(nopolBaru, jenisBaru,set);
                jumlah++;
                System.out.println("Data berhasil ditambahkan!");
            }
        }
        return jumlah;
    }
    public void tampilkanStnk(Scanner in) {
        System.out.println("========================================");
        System.out.println("         D A F T A R   S T N K");
        System.out.println("========================================");
        for(int i=0;i<malang.length;i++){
            if(malang[i]!=null){//defend kalau rakyat masih null
                if(malang[i].getStnk()!=null)//defend kalau rakyat tidak punya stnk(gtw gunanya kapan)
                System.out.println((i+1)+". Nopol :"+malang[i].getStnk().getNopol());
            }
        }
        System.out.print("Tekan Enter untuk lanjut...");
        in.nextLine();
    }
    //background components
    public void keputusanTilang(Scanner in, rakyat a){
        //apakah ditilang ata tidak
        System.out.println("Apakah akan ditilang?(y/n)");
        String keputusan=in.next();
        
        
        if (keputusan.equalsIgnoreCase("y")){
            //jika denda sudah 10, maka harus bayar dulu
            if (a.cekJumlahDenda()){
                System.out.println("denda max");
                a.bayarDendaAkumulasi(in);
            }
            System.out.println("Menambahkan denda pelanggaran...");
            System.out.println("Beri catatan pelanggaran...");
            in.nextLine();
            String pelanggaran=in.nextLine();
            
            System.out.println("Tambahkan nominal denda pelanggaran...");
            double denda=in.nextDouble();
            //menambahkan denda
            a.tambahDenda(pelanggaran,denda);
        }else{
            System.out.println("Target dimaafkan");
        }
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
    public boolean cekMasaBerlakuStnk(stnk tes){
        LocalDate tglExp=tes.getMasaBerlaku();
        if(!tglExp.isBefore(LocalDate.now())){
            return true;
        }return false;
    }
    public boolean cekMasaBerlakuSim(sim tes){
        LocalDate tglExp=tes.getMasaBerlaku();
        if(!tglExp.isBefore(LocalDate.now())){
            return true;
        }return false;
    }
    //load data awal
    public void muatDummy(){
        
        malang[0]= new rakyat("hisyam",123123);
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
        malang[1]= new rakyat("fadel",123321);
        malang[1].buatStnk("N5678AD", "Vario",LocalDate.of(2026, 12, 25));
        malang[2]= new rakyat("ren",121212);
        malang[2].buatStnk("N0987AU", "Fazzio",LocalDate.of(2026, 12, 25));
        
        //sync stnk rakyat ke master data
        for(int i=0;i<malang.length;i++){
            if(malang[i]!=null){
            this.daftarStnk.add(malang[i].getStnk());
            }
        }
    }
}
