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
        calcularPuntosEvento(A, B, C, marca);

    }
    
    @Override
    public String toString() {
            
        StringBuilder sb = new StringBuilder();
        sb.append("Lanzamiento de peso: ").append("marca=").append(marca).append(" metros, puntos=").append(puntos);
        return sb.toString();

        }
}
