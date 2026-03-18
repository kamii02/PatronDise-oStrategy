package org.kami.ColorsConsola;
/**
 * Clase utilitaria que contiene códigos ANSI para imprimir
 * texto con colores en la consola.
 *
 * Estos códigos permiten mejorar la visualización de los mensajes
 * en aplicaciones de consola, como menús o advertencias.
 *
 * Cada constante representa un color diferente y debe combinarse
 * con RESET para volver al color original de la consola.
 * Autor: Camila Prada
  */
public class ColoresRGB {
    /**
     * Código ANSI para restablecer el color de la consola al valor por defecto.
     */
    public static final String RESET = "\u001B[0m";

    /**
     * Código ANSI para mostrar texto en color azul.
     */
    public static final String AZUL = "\u001B[34m";

    /**
     * Código ANSI para mostrar texto en color verde.
     */
    public static final String VERDE = "\u001B[32m";

    /**
     * Código ANSI para mostrar texto en color amarillo.
     */
    public static final String AMARILLO = "\u001B[33m";

    /**
     * Código ANSI para mostrar texto en color rojo.
     */
    public static final String ROJO = "\u001B[31m";

    /**
     * Código ANSI para mostrar texto en color morado.
     */
    public static final String MORADO = "\u001B[35m";

    /**
     * Código ANSI para mostrar texto en color cian.
     */
    public static final String CIAN = "\u001B[36m";

}
