/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
//Bina kelas
public class Kereta {
    //ishtiharkan atribut
    String data;
    String jenama;
    String warna;
    int tahun;
    
   public void getData(String d, String j, String w, int t){
       data = d;
       jenama = j;
       warna = w;
       tahun = t;
   }
   //mencipta method
   public void paparInfo(){
       System.out.println("---" + data + "---");
       System.out.println("Jenama: " + jenama);
       System.out.println("Warna: " + warna);
       System.out.println("Tahun: " + tahun);
       System.out.println("------------");
       System.out.println("            ");
   }
   //mencipta fungsi utama
   public static void main(String [] args){
       //mencipta objek pertama
       Kereta k1 = new Kereta();
       k1.getData("Data Kereta Ke-1", "honda", "biru", 2020);
       k1.paparInfo();
       
       //mecipta objek kedua
       Kereta k2 = new Kereta();
       k2.getData("Data Kereta Ke-2", "suzuki", "hijau", 2019);
       k2.paparInfo();
       
       //mencipta objek ke-tiga
       Kereta k3 = new Kereta();
       k3.getData("Data Kereta Ke-3", "fiat", "brown", 2018);
       k3.paparInfo();
   }
}
