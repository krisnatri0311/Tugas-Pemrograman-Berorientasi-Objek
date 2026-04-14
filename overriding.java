/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspbo;


// Kelas induk
class Transportasi {
    public void berjalan() {
        System.out.println("Transportasi sedang berjalan.");
    }
}
// Kelas anak
class SepedaMotor extends Transportasi {
    @Override
    public void berjalan() {
        System.out.println("Sepeda motor berjalan dengan mesin.");
    }
}
public class overriding {
    public static void main(String[] args) { 
        Transportasi t1 = new Transportasi();
        t1.berjalan();
        SepedaMotor t2 = new SepedaMotor();
        t2.berjalan();
        // Polimorfisme
        Transportasi t3 = new SepedaMotor();
        t3.berjalan(); // tetap milik SepedaMotor
    }
}

