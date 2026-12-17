package tesrepo;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class Rakyat {
    private String nama;
    private int nik;
    private Sim sim;
    //denda maksimal 10
    private Denda daftarDenda[]=new Denda[10];
    private ArrayList<Denda> riwayatDenda = new ArrayList<>();
    
    private int jumlahDenda=0;//counter denda sekaligus referensi indeks pada daftar denda
    private Stnk stnk;
    
    
    Rakyat(String nama,int nik){
        this.nama=nama;
        this.nik=nik;
    }
    //tambah sim rakyat
    public void buatSim(String jenisSim,LocalDate masaBerlaku){
        this.sim = new Sim(this.nama,this.nik,jenisSim,masaBerlaku);
    }
    //tambah stnk rakyat
    public void buatStnk(String nopol,String jenisKendaraan,LocalDate jatuhTempo){
        this.stnk=new Stnk(this.nama,this.nik, nopol, jenisKendaraan,jatuhTempo);
    }
    /*
    P E N I L A N G A N
    */
    //tambah denda jika ketilang
        public boolean cekJumlahDenda(){
            if (jumlahDenda==10){
                return true;
            }
            return false;
        }
        
        public void tambahDenda(String pelanggaran, double nominalDenda){
           boolean terisi=false;
            for(int i=0;i<daftarDenda.length;i++){
               if(daftarDenda[i]==null){
                this.daftarDenda[i]= new Denda(pelanggaran,nominalDenda);
                jumlahDenda++;
                terisi=true;
               }
               if(terisi==true){
                   break;
               }
           }
        }
        public void bayarDendaAkumulasi(Scanner in){
            printDenda();
            double totalTagihan=0;
            //menjumlahkan total denda
            for(int i=0;i<daftarDenda.length;i++){
                if (daftarDenda[i]!=null){
                    totalTagihan+=daftarDenda[i].getNominalDenda();
                }
            }
            System.out.printf("Jumlah yang harus dibayar: Rp%.2f%n", totalTagihan);

            //bayar denda
                System.out.println("Opsi bayar:");
                System.out.println("1. bayar nyicil");
                System.out.println("2. bayar semua");
                
                boolean pilihanValid = false;
            do {
                System.out.print("Pilih: ");
                int pilihanUser = in.nextInt();
                in.nextLine();
                switch (pilihanUser) {
                    case 1: {
                        pilihanValid = true;
                        int dendaDipilih;
                        boolean nomorValid = false;
                        do {
                            System.out.print("Pilih denda yang akan dibayar (nomor): ");
                            dendaDipilih = in.nextInt();
                            in.nextLine();
                            if (dendaDipilih < 1 || dendaDipilih > daftarDenda.length
                                    || daftarDenda[dendaDipilih - 1] == null) {
                                System.out.println("Nomor denda tidak valid.");
                            } else {
                                nomorValid = true;
                            }
                        } while (!nomorValid);

                        daftarDenda[dendaDipilih - 1].bayarDenda();
                        riwayatDenda.add(daftarDenda[dendaDipilih - 1]);
                        daftarDenda[dendaDipilih - 1] = null;
                        jumlahDenda--;
                        break;
                    }
                    case 2:
                        pilihanValid = true;
                        System.out.println("Membayar semua denda");
                        for (int i = 0; i < daftarDenda.length; i++) {
                            if (daftarDenda[i] != null) {
                                daftarDenda[i].bayarDenda();
                                riwayatDenda.add(daftarDenda[i]);
                                daftarDenda[i] = null;
                            }
                        }
                        jumlahDenda = 0;
                        break;
                    default:
                        System.out.println("Pilihan invalid");
                }
            } while (!pilihanValid);
        }
        //getter
        public Stnk getStnk(){ return this.stnk;}
        public Sim getSim(){ return this.sim;}
        public String getNama(){ return this.nama;}
        public int getNik(){ return this.nik;}

        public void printDenda(){
            for(int i=0;i<daftarDenda.length;i++){
                if (daftarDenda[i]==null){
                   System.out.println(i+1+". [Slot Denda Kosong]");//menampilkan ruang kosong denda
                }else{
                   System.out.println(i+1+". "+daftarDenda[i].getInfoPelanggaran()); //menampilkan denda belum bayar
                }
            }
        }
}
