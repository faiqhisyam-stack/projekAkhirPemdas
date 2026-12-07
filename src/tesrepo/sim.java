package tesrepo;
import java.time.LocalDate;

public class sim {
    private String nama,nik,jenisSim; 
    LocalDate masaBerlaku;
    
    sim(){
        nama=null;
        nik=null;
        jenisSim=null;
        masaBerlaku=null;
    }
    sim(String a,String b,String c,LocalDate d){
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
    public void tampilkanSim(){
        System.out.println("Surat Izin Mengemudi");
        System.out.println("--------------------");
        System.out.println("Nama: "+nama);
        System.out.println("NIK: "+nik);
        System.out.println("Jenis: "+jenisSim);
        System.out.println("Berlaku sampai: "+masaBerlaku);
    }
}
