/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t.pemrogramanlanjutan;

import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class TPemrogramanlanjutan {

    /**
     * @param args the command line arguments
     */
    static double LuasPersegiPanjang(double panjang, double lebar){
        return panjang * lebar;
    }
    static double luassegitiga(double alas, double tinggi){
        return 0.5 * alas * tinggi;
    }
    static double luaslingkaran(double r){
        return Math.PI *r*r;
    }
    public static void main(String[] args) {
        // TODO codeapplication logic here
        
    double p = Double.parseDouble(JOptionPane.showInputDialog("masukkan panjang"));
    double l = Double.parseDouble(JOptionPane.showInputDialog("masukkan lebar"));
    double luasPP = LuasPersegiPanjang(p, 1);
    
    double a = Double.parseDouble(JOptionPane.showInputDialog("masukkan alas"));
    double t = Double.parseDouble(JOptionPane.showInputDialog("masukkan tinggi"));
    double luasS = luassegitiga(a, t);
    
    double r = Double.parseDouble(JOptionPane.showInputDialog("masukkan jari-jari:"));
    double luasL = luaslingkaran(r);
    
    String hasil =
            "luas persegi panjang = "+ luasPP +
            "\nluas segitiga = "+ luasS +
            "\nluas Lingkaran = "+String.format("%.2f", luasL);
    JOptionPane.showMessageDialog(null, hasil);
    }
    

}