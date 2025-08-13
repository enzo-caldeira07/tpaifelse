/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tpaifelse;
import javax.swing.JOptionPane;
/**
 *
 * @author Vitor
 */
// exerciício tpa
public class TpaIFELSE {

    public static void main(String[] args) {
     
        //declarando variaveis
        
    int numero1 = Integer.parseInt(JOptionPane.showInputDialog("digite o primeiro número:"));
int numero2 = Integer.parseInt(JOptionPane.showInputDialog("digite o segundo número:"));

//il else usando <>

if (numero1 > numero2) {
JOptionPane.showMessageDialog(null, "o primeiro número e maior");
} else if (numero1 < numero2) {
 JOptionPane.showMessageDialog(null, "o segundo número e maior");
}  

//if else usando =!

     if (numero1 == numero2) {
JOptionPane.showMessageDialog(null, "os números são iguais");
} else if (numero1 != numero2) {
 JOptionPane.showMessageDialog(null, "os números são diferentes");
} 
     
     // if else usando <>=
     
      if (numero1 <= numero2) {
JOptionPane.showMessageDialog(null, "o primeiro número é menor ou igual ao segundo");
} else if (numero1 >= numero2) {
 JOptionPane.showMessageDialog(null, "o primeiro número é maior ou igual ao segundo");
}    
    }
    }


