/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author osman
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        System.out.println("EVA_1_6");
        double area;
        double radio;
        double pi;
        //INICIALIZACION:
        pi = 3.1416;
        radio = 5;
        area = pi * radio * radio;
        //IMPRIMIR:
        System.out.println("El valor de un circulo de radio 5 es:");
        System.out.println(area);
        //NUEVO CIRCULO DE RADIO 100
        radio = 100;
        area = pi *radio *radio;
        System.out.println("El valor de un circulo de radio 100 es:");
        System.out.println(area);
        
       
    }
}
