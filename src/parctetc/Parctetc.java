/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package parctetc;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Parctetc {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
 
        
        
        
        char ch = JOptionPane.showInputDialog("Enter a letter").toUpperCase().charAt(0);
        System.out.println("The letter is " + ch);
        
        boolean tue;
        tue = Character.isLetter(ch);
        System.out.println(ch +" is a letter " + tue);
        
        String sent= "";
        sent = JOptionPane.showInputDialog("Enter a sentence");
        System.out.println(sent.length());
        int q = 0;
        
        q = sent.indexOf("m");
        System.out.println(q);
       
        char moo = ' ';
        moo = sent.charAt(7); 
        System.out.println(moo);
        
        String substr= "";
        substr = sent.substring(3,sent.length()-1);
        System.out.println(substr);
        
    }
    
}
