package tesrepo;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class rakyat {
    private String nama;
    private int nik;
    private sim sim;
    //denda maksimal 10
    private denda daftarDenda[]=new denda[10];
    private ArrayList<denda> riwayatDenda = new ArrayList<>();
    
    private int jumlahDenda=0;//counter denda sekaligus referensi indeks pada daftar denda
    private stnk stnk;
    
    
    rakyat(String nama,int nik){
        this.nama=nama;
        this.nik=nik;
    }
    //tambah sim rakyat
    public void buatSim(String jenisSim,LocalDate masaBerlaku){
        this.sim = new sim(this.nama,this.nik,jenisSim,masaBerlaku);
    }
    //tambah stnk rakyat
    public void buatStnk(String nopol,String jenisKendaraan,LocalDate jatuhTempo){
        this.stnk=new stnk(this.nama,this.nik, nopol, jenisKendaraan,jatuhTempo);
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
                this.daftarDenda[i]= new denda(pelanggaran,nominalDenda);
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
            System.out.printf("%5s Rp%.2f" ,"Jumlah yang harus di bayar: Rp.",totalTagihan);

            //bayar denda
                System.out.println("Opsi bayar:");
                System.out.println("1. bayar nyicil");
                System.out.println("2. bayar semua");
                
                boolean pilihanValid=false;
                do{
                   int pilihanUser=in.nextInt();
                switch(pilihanUser){
                    
                    case 1:
                        pilihanValid=true;
                        System.out.println("pilih denda yang akan dibayar (nomor)");
                        int dendaDipilih=in.nextInt();
                        daftarDenda[dendaDipilih-1].bayarDenda();
                        this.riwayatDenda.add(daftarDenda[dendaDipilih-1]);//denda terbayar ditambahkan ke daftar riwayat agar bisa di lihat kembali
                        daftarDenda[dendaDipilih-1]=null;//denda yg sudah dibayar dihapus dari array denda agar bisa diisi kembali
                        jumlahDenda--;
                        break;
                    case 2:
                        pilihanValid=true;
                        System.out.println("membayar semua denda");
                        
                        for(int i=0;i<daftarDenda.length;i++){
                            if (daftarDenda[i]!=null){
                                daftarDenda[i].bayarDenda();
                                riwayatDenda.add(daftarDenda[i]);
                                daftarDenda[i]=null;
                            }
                        }
                        jumlahDenda=0;
                        break;
                    default:
                        System.out.println("Pilihan invalid");
                }
                }while(!pilihanValid);
            }
        //getter
        public stnk getStnk(){ return this.stnk;}
        public sim getSim(){ return this.sim;}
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
