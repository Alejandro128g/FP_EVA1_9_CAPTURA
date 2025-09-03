/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        
        Scanner captu =new Scanner (System.in);//CREAMOS EL SCANER
       
        
        String nombre;
        int edad;
        double promedio;
        
        
        System.out.println("Introduse tu nombre");
        System.out.println("Introduse tu edad");
        System.out.println("Introduse tu promedio");
        
        //COMO CAPTURAR EN JAVVA
        nombre=captu.nextLine();//CAPTURA TEXTO
        edad=captu.nextInt();
        promedio=captu.nextDouble();
        
        
        System.out.println("Nombre capturado es: ");
        System.out.println(nombre);
        
        System.out.println("Tu edad es: ");
        System.out.println(edad);
        
        System.out.println("Tu promedio es: ");
        System.out.println(promedio);
    }
}
