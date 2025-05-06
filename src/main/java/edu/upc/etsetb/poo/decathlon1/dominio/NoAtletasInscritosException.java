/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 *
 * @author franc
 */
public class NoAtletasInscritosException extends Exception {

    /**
     * Creates a new instance of <code>NoAtletasInscritosException</code>
     * without detail message.
     */
    public NoAtletasInscritosException() {
    }

    /**
     * Constructs an instance of <code>NoAtletasInscritosException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public NoAtletasInscritosException(String msg) {
        super(msg);
    }
}
