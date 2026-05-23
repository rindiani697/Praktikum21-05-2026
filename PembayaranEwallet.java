/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum21052026;

/**
 *
 * @author ACER
 */
public class PembayaranEwallet extends Pembayaran{
     private String namaEwallet;

    public PembayaranEwallet(String namaEwallet, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaEwallet = namaEwallet;
    }

    public String getNamaEwallet() {
        return namaEwallet;
    }

    public void setNamaEwallet(String namaEwallet) {
        this.namaEwallet = namaEwallet;
    }

     @Override
    public void prosesPembayaran(){
        System.out.println("Pembayaran Melalui E-wallet");
        System.out.println("Nama E-waleet : "+namaEwallet);
        System.out.println("IdTransaksi   :"+idTransaksi);
        System.out.println("Jumlah Bayar  : Rp. "+jumlahBayar);
    }
     
     
}
