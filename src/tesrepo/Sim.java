package tesrepo;
import java.time.LocalDate;

public class Sim {
    private String nama,jenisSim;
    private int nik;
    LocalDate masaBerlaku;
    
    Sim(){
        nama=null;
        nik=0;
        jenisSim=null;
        masaBerlaku=null;
    }
    Sim(String a,int b,String c,LocalDate d){
        nama=a;
        nik=b;
        jenisSim=c;
        masaBerlaku=d;
    }
    //fungsi cek masa berlaku
    public boolean cekMasaBerlaku(){
        return !this.masaBerlaku.isBefore(LocalDate.now());
    }
    public String getJenisSim(){
        return jenisSim;
    }
    public void getSim(){
        System.out.println("Surat Izin Mengemudi");
        System.out.println("--------------------");
        System.out.println("Nama: "+nama);
        System.out.println("NIK: "+nik);
        System.out.println("Jenis: "+jenisSim);
        System.out.println("Berlaku sampai: "+masaBerlaku);
    }

    LocalDate getMasaBerlaku() {return this.masaBerlaku;}
}
