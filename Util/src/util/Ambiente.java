package util;

import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;

public class Ambiente {
    
    public static void checarAmbientes(){
        LookAndFeelInfo[] looks = UIManager.getInstalledLookAndFeels();
        for (LookAndFeelInfo look : looks){
            System.out.println(look.getClassName());
        }
    }

    public static void setAmbiente(String ambiente) {
        String lookAndFeel = "";
        switch (ambiente) {
            case "Nimbus" -> 
                lookAndFeel = "javax.swing.plaf.nimbus.NimbusLookAndFeel";
            case "Metal" -> 
                lookAndFeel = "javax.swing.plaf.metal.MetalLookAndFeel";
            case "GTK" -> 
                lookAndFeel = "com.sun.java.swing.plaf.gtk.GTKLookAndFeel";
            case "Motif" -> 
                lookAndFeel = "";
            case "Windows" -> 
                lookAndFeel = "";
            case "Classic" -> 
                lookAndFeel = "";
        }

        try {
            UIManager.setLookAndFeel(lookAndFeel);
        } catch (Exception ex) {
            System.out.println("Error!!! " +ex);
            System.exit(0);
        }
    }
}