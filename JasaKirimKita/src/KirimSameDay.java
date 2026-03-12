/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class KirimSameDay extends PaketPengiriman implements DiskonOngkir {

    public KirimSameDay(double ongkirDasar, double hargaPaket) throws DataKirimTidakValidException {
        super("Kirim sameDay", ongkirDasar, hargaPaket);
    }

    @Override
    public double hitunTotalHarga() {
        return ongkirDasar;
    }

    @Override
    public void cetakInfoDiskon(int hargaPaket) {
        if (hargaPaket > 30000 && hargaPaket < 40000) {
            ongkirDasar = ongkirDasar - hargaPaket;
        }
        if (hargaPaket > 40000) {
            ongkirDasar = ongkirDasar - 40000;
        }
    }
}
