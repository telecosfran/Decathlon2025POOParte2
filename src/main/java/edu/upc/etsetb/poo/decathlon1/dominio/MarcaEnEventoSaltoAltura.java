/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author paco.gutierrez
 */
public class MarcaEnEventoSaltoAltura extends MarcaEnEventoDeCampo {
    
    public static double A = 0.8465;
    public static double B = 75;    
    public static double C = 1.42;
    
    public MarcaEnEventoSaltoAltura(double marca){
        
        super(marca);
    
    }
    
    @Override
    public String toString() {
            
            String nombreEvento = "Salto de altura";
            StringBuilder sb = new StringBuilder();
            
            sb.append(String.format("%-21s", nombreEvento + ":"));
            sb.append(" marca=").append(marca).append(" ").append("centimetros")
            .append(", puntos=").append(puntos);

            return sb.toString();
        }
}
