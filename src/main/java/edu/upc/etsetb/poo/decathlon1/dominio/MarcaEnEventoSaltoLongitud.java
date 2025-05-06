/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author paco.gutierrez
 */
public class MarcaEnEventoSaltoLongitud extends MarcaEnEventoDeCampo{
    
    public static double A = 0.14354;
    public static double B = 220;    
    public static double C = 1.40;
    
    public MarcaEnEventoSaltoLongitud(double marca){
        
        super(marca);
        calcularPuntosEvento(A, B, C, marca);
    }
    
    @Override
    public String toString() {
            
        StringBuilder sb = new StringBuilder();
        sb.append("Salto de longitud: ").append("marca=").append(marca).append(" centimetros, puntos=").append(puntos);
        return sb.toString();
        }
}
