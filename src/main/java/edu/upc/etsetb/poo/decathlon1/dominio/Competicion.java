package edu.upc.etsetb.poo.decathlon1.dominio;

/**
 * Clase para gestionar la competición.
 */
public class Competicion {

    private final String nombre;
    private final String fecha;
    private final String lugar;
    private int numInscritos = 0;

    /**
     * Método constructor de la clase. Se le pasa la información de la
     * competición (nombre, fecha y lugar de la comoetición).
     *
     * @param nombre Nombre.
     * @param fecha Fecha.
     * @param lugar Lugar.
     */
    public Competicion(String nombre, String fecha, String lugar) {

        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
    }

    /**
     * Método getter. Devuelve el número de inscritos.
     *
     * @return Devuelve el número de inscritos.
     */
    public int getNumInscritos() {

        return this.numInscritos;
    }

    /**
     * La primera vez que se invoca devolverá el número 1, la segunda el 2, etc.
     *
     * @return Devuelve el siguiente número de Inscripción.
     */
    public int obtenerSiguienteNumInscripcion() {

        this.numInscritos++;
        return this.numInscritos;
    }

    /**
     * Método toString() de la clase.
     *
     * @return String con la información de la competición; a continuación se
     * muestra un ejemplo:<br>
     * Nombre de la competición: Valencia2022 Fecha de celebración: 20220329
     * Número de atletas inscritos: 60
     */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Nombre de la competición: ").append(this.nombre).append("\n");
        sb.append("Fecha de celebración: ").append(this.fecha).append("\n");
        sb.append("Lugar de competición: ").append(this.lugar).append("\n");
        sb.append("Número de atletas inscritos: ").append(this.numInscritos);
        return sb.toString();
    }

}
