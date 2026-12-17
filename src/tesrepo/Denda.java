package tesrepo;
import java.time.LocalDate;

public class Denda {
    private String jenisDenda;
    private double nominalDenda;
    private LocalDate tanggalDenda;
    private boolean statusBayar;
    
    public Denda(String jenisDenda, double nominalDenda){
        this.jenisDenda=jenisDenda;
        this.nominalDenda=nominalDenda;
        this.tanggalDenda=LocalDate.now();
        this.statusBayar=false;
    }
    public void bayarDenda(){
        this.statusBayar=true;
    }
    public String getInfoPelanggaran(){
        String status=statusBayar? "Lunas":"Belum bayar";
        return tanggalDenda+"|"+jenisDenda+"|"+nominalDenda+"|"+status;
    }
    public double getNominalDenda(){ return this.nominalDenda;}
}
