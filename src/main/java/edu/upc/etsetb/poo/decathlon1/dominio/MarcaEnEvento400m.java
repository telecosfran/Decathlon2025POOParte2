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
        }
        
        @Override
        public String toString() {
            
            String nombreEvento = "400 metros lisos";
            StringBuilder sb = new StringBuilder();
            
            sb.append(String.format("%-21s", nombreEvento + ":"));
            sb.append(" marca=").append(marca).append(" ").append("segundos")
            .append(", puntos=").append(puntos);

            return sb.toString();
        }
    
}
