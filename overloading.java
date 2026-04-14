/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspbo;


class Minuman {
    // Method tanpa parameter
    public void minum() {
        System.out.println("Sedang minum.");
    }
    // Method dengan 1 parameter
    public void minum(String jenis) {
        System.out.println("Sedang minum " + jenis);
    }
    // Method dengan 2 parameter
    public void minum(String jenis, int jumlah) {
        System.out.println("Sedang minum " + jenis + " sebanyak " + jumlah + " gelas");
    }
}
public class overloading {
    public static void main(String[] args) {
        Minuman m = new Minuman();
        m.minum();
        m.minum("teh");
        m.minum("kopi", 2);
    }
}

    

