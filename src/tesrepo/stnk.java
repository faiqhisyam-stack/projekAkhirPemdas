package tesrepo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Month;

public class stnk {
    //identitas pemilik
    private String nama;
    private int nik;
    //identitas kendaraan
    private String nopol, jenisKendaraan, warna,noRangka,noMesin;
    private LocalDate  today=LocalDate.now();
    private int jumlahStnk=0;
    public LocalDate masaberlaku;

    //constructor
    //membuat stnk
    public stnk(String nama,int nik, String nopol,String jenisKendaraan, LocalDate jatuhTempo){
        this.nama=nama;
        this.nik=nik;
        this.nopol = nopol;
        this.jenisKendaraan = jenisKendaraan;
        warna = null;
        noRangka = null;
        noMesin = null;
        masaberlaku=jatuhTempo;
    }
    //edit stnk di satlantas
    public stnk(String nopolBaru, String jenisBaru,LocalDate set){
        
    }
    public void stnkBaru(String nopol, String jenisKendaraan) {
        this.nopol = nopol;
        this.jenisKendaraan = jenisKendaraan;
        this.masaberlaku=LocalDate.now().plusYears(5);
        this.jumlahStnk++;
    }
    //Getter
    public String getNopol() {    return nopol;}
    public String getJenis() {    return jenisKendaraan;}
    public LocalDate getMasaBerlaku(){    return this.masaberlaku;}
    
    //Get Stnk full di satlantas
    public void cetakStnk(){
        //identitas pemilik
        System.out.println("Nama pemilik: "+this.nama);
        System.out.println("NIK pemilik: "+this.nik);
        //identitas kendaraan
        System.out.println("Nomor TNKB: "+this.nopol);
        System.out.println("Tipe kendaraan: "+this.jenisKendaraan);
        System.out.println("Berlaku sampai: "+this.masaberlaku);
        
    }
    //Setter
    public void setNopol(String nopol) {
        this.nopol = nopol;
    }
    public void setJenis(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
    }
    public void setMasaBerlaku(){
        this.masaberlaku = this.masaberlaku.plusYears(5);
    }

    public boolean cocok(String cekNopol, String cekJenis) {
        return nopol.equalsIgnoreCase(cekNopol) && jenisKendaraan.equalsIgnoreCase(cekJenis);
    }
   
}