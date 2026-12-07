package tesrepo;

public class rakyat {
    private String nama,nik;
    private sim sim;
    private denda daftarDenda[];
    private stnk stnk;
    
    rakyat(String nama,String nik){
        this.nama=nama;
        this.nik=nik;
        this.daftarDenda=new denda[5];
    }
    
}
