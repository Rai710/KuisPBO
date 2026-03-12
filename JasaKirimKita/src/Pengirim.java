/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class Pengirim {
    private String idPengirim;
    private String nama;
    
    private static int counter = 1;
    public Pengirim(String nama){
        this.idPengirim = String.format("P%03d", counter++);
        this.nama = nama;
    }
    public String getNama(){
        return nama;
    }
}
