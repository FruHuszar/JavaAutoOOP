package main;

import modell.Auto;

public class Program {
    public static void main(String[] args) {
        
        Auto kocsi = new Auto(); 
        
        kocsi.tankol();
        System.out.println(kocsi.toString());
        System.out.println("---------------");

        kocsi.megy();
        System.out.println(kocsi.sikerultE("🚗")); 

        kocsi.setBeindit(true);
        System.out.println(kocsi.sikerultE("🔑")); 

        kocsi.megy();
        System.out.println(kocsi.sikerultE("🚗")); 
    }
}