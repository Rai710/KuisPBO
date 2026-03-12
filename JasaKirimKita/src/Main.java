/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */

import java.lang.reflect.Array;
import java.util.Scanner;
import javax.swing.InputMap;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pengirim[]dataPengirims = new Pengirim[100];
        PaketPengiriman[] dataPaketPengiriman = new PaketPengiriman[1];
        int jumlahPesanan = 0;
        while(true){
            System.out.println("1. Tambah Pengiriman");
            System.out.println("2.  Keluar");
            System.out.println("Pilih menu : ");
            String pilihan = input.nextLine();
            if(pilihan.equals("2")) break;
            
            if(pilihan.equals("1")){
                if(jumlahPesanan >= 100){
                    System.out.println("Jumlah pesanan Penuh");
                    continue;
                }
                try{
                    System.out.println("Nama : ");
                    String nama = input.nextLine();
                    
                    System.out.println("Harga paket : ");
                    double harga = input.nextDouble();
                    System.out.println("Ongkir dssar : ");
                    double ongkir = input.nextDouble();
                    
                    System.out.println("Jenis pengiriman : (1. Kurir regular 2. kurir ekspres 3. kurir sameday");
                    String jenis = input.nextLine();
                    
                    if(jenis.equals("1")){
                        dataPaketPengiriman[jumlahPesanan] = new KirimReguler(ongkir,harga);
                    } else if(jenis.equals("2")){
                        dataPaketPengiriman[jumlahPesanan] = new KirimEkspres(ongkir, harga);
                    } else if(jenis.equals("3")){
                        dataPaketPengiriman[jumlahPesanan] = new KirimSameDay(ongkir, harga);
                    }
                    dataPengirims[jumlahPesanan] = new Pengirim(nama);
                    
                    jumlahPesanan++;
                    
                    System.out.println("OKE BERHASIL DITAMBAH");
                } catch(DataKirimTidakValidException e){
                    System.out.println(e.getMessage());
                } catch(Exception e){
                    System.out.println("INPUT BUKAN ANGKA");
                }
            }
        }
        
        System.out.println("Rekap");
        for(int i = 0; i < jumlahPesanan; i++){
            System.out.println("Data pengirim " + dataPengirims[1].getNama());
            System.out.println("Paket " + dataPaketPengiriman[1].getNamaPaket());
            System.out.println("Total ongkir " + (long) dataPaketPengiriman[i].hitunTotalHarga());
        }
        System.out.println("----------------------------");
    }

}
