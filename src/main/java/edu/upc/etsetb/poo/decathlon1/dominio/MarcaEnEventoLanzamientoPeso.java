/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author paco.gutierrez
 */
public class MarcaEnEventoLanzamientoPeso extends MarcaEnEventoDeCampo {
    
    public static double A = 51.39;
    public static double B = 1.5;    
    public static double C = 1.05;
    
    public MarcaEnEventoLanzamientoPeso(double marca){
        
        super(marca);
    
    }
    
    @Override
    public String toString() {
            
            String nombreEvento = "Lanzamiento de peso";
            StringBuilder sb = new StringBuilder();
            
            sb.append(String.format("%-21s", nombreEvento + ":"));
            sb.append(" marca=").append(marca).append(" ").append("metros")
            .append(", puntos=").append(puntos);

            return sb.toString();
        }
}
