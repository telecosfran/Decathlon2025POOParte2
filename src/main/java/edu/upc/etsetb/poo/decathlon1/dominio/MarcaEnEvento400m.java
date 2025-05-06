/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author paco.gutierrez
 */
public class MarcaEnEvento400m extends MarcaEnEventoDePista{
    
        public static double A = 1.53775;
        public static double B = 82;    
        public static double C = 1.81;
        
        public MarcaEnEvento400m(double marca){
        
            super(marca);
            calcularPuntosEvento(A, B, C, marca);

        }
        
        @Override
        public String toString() {
            
        StringBuilder sb = new StringBuilder();
        sb.append("400 metros lisos: ").append("marca=").append(marca).append(" segundos, puntos=").append(puntos);
        return sb.toString();
        }
    
}
