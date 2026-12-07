package tesrepo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Month;

public class stnk {
    private String nopol, jenisKendaraan, warna,noRangka,noMesin;
    private LocalDate  today=LocalDate.now();
    private int jumlahStnk=0;
    public LocalDate masaberlaku;

    //constructor
    public stnk() {
        nopol = null;
        jenisKendaraan = null;
        warna = null;
        noRangka = null;
        noMesin = null;
        masaberlaku=null;
    }
    public stnk(String nopol,String jenisKendaraan, LocalDate jatuhTempo){
        this.nopol = nopol;
        this.jenisKendaraan = jenisKendaraan;
        warna = null;
        noRangka = null;
        noMesin = null;
        masaberlaku=jatuhTempo;
    }
    public void stnkBaru(String nopol, String jenisKendaraan) {
        this.nopol = nopol;
        this.jenisKendaraan = jenisKendaraan;
        this.masaberlaku=LocalDate.now().plusYears(5);
        this.jumlahStnk++;
    }
    //Getter
    public String getNopol() {
        return nopol;
    }
    public String getJenis() {
        return jenisKendaraan;
    }
    //Setter
    public void setNopol(String nopol) {
        this.nopol = nopol;
    }
    public void setJenis(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
    }

    public boolean cocok(String cekNopol, String cekJenis) {
        return nopol.equalsIgnoreCase(cekNopol) && jenisKendaraan.equalsIgnoreCase(cekJenis);
    }
   
}