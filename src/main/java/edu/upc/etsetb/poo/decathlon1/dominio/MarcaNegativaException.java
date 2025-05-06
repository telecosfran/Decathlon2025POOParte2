/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author franc
 */
public class MarcaNegativaException extends Exception {

    /**
     * Creates a new instance of <code>MarcaNegativaException</code> without
     * detail message.
     */
    public MarcaNegativaException() {
    }

    /**
     * Constructs an instance of <code>MarcaNegativaException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public MarcaNegativaException(String msg) {
        super(msg);
    }
}
