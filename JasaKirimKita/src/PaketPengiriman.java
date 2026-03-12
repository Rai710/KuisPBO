/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketPengiriman {
    protected String namaPaket;
    protected double ongkirDasar;
    protected double hargaPket;
    
    public PaketPengiriman(String namaPaket, double ongkirDasar, double  hargaPaket) throws DataKirimTidakValidException{
        if(ongkirDasar < 0){
            throw new DataKirimTidakValidException("[ERROR!!] ongkir dasar tidak boleh kurang dari 0");
        }
        if(hargaPaket < 0){
            throw new DataKirimTidakValidException("[ERROR!!] harga dasar tidak boleh kurang dari 0");
        }
        this.namaPaket = namaPaket;
        this.ongkirDasar = ongkirDasar;
        this.hargaPket = hargaPaket;
    }
    public String getNamaPaket(){
        return namaPaket;
    }
    public abstract double hitunTotalHarga();
}
