package tesrepo;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Month;

public class tilang {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        satlantas app = new satlantas();
        //loading dummy
        app.muatDummy();
        //tanggal saat ini
        LocalDate today=LocalDate.now();

        stnk[] dataStnk = new stnk[67];
        
        // [plat nomor, Tipe(jenis), masa berlaku hingga
        dataStnk[0] = new stnk("N1234AL", "Beat",LocalDate.of(2025, Month.DECEMBER, 25));
        dataStnk[1] = new stnk("N5678AD", "Vario",LocalDate.of(2026, Month.DECEMBER, 25));
        dataStnk[2] = new stnk("N0987AU", "Fazzio",LocalDate.of(2026, Month.DECEMBER, 25));
        dataStnk[3] = new stnk("N3333PR", "KLX",LocalDate.of(2026, Month.DECEMBER, 25));
        int jumlah = 4;
        
     //motor datang
        String pilihanUser = "";
        do {//lapis 0
            pilihanUser = app.tampilkanMainMenu(in);
            switch (pilihanUser){
                case "1"://mulai tilang
                    app.mulaiTilang(in);
                    break;
                case "2"://login petugas satpas
                    boolean statusLogin= app.loginSatpas(in);
                    if (statusLogin){
                        do{//lapis 1
                        pilihanUser = app.tampilkanMenu(in);
                        switch (pilihanUser) {
                            case "1":
                                // cek stnk
                                app.cekStnk(in, dataStnk, jumlah);
                                break;
                            case "2":
                                // edit stnk
                                app.editStnk(in, dataStnk, jumlah);
                                break;
                            case "3":
                                // lihat semua
                                app.tampilkanStnk(in);
                                break;
                            case "4":
                                //catat tilang

                                break;
                            case "0":
                                System.out.println("Keluar...");
                                break;
                            default:
                                System.out.println("Pilihan tidak valid.");
                        }
                        }while(pilihanUser.equals("0"));
                    }
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (!pilihanUser.equals("0"));
    }
}