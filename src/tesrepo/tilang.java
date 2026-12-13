package tesrepo;

import java.util.Scanner;

public class tilang {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        satlantas app = new satlantas();
        //loading dummy
        app.muatDummy();
        /*
        Informasi yg mungkin berguna
        untuk lgin ke satpas, pakai usn/pw = polisibaik/123
        untuk melihat data dummy untuk dicoba, buka class satlantas dan scroll paling bawah
        
        */
     //program start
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
                                app.cekStnk(in);
                                break;
                            case "2":
                                // edit stnk
                                app.editStnk(in);
                                break;
                            case "3":
                                // lihat semua
                                app.tampilkanStnk(in);
                                break;
                            case "0":
                                System.out.println("Keluar...");
                                break;
                            default:
                                System.out.println("Pilihan tidak valid.");
                        }
                        }while(!pilihanUser.equals("0"));
                    }
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (!pilihanUser.equals("0"));
    }
}