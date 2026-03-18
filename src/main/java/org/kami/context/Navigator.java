package org.kami.context;

import org.kami.interfaces.EstrategiaRuta;

/**
 * Clase Navigator que actúa como el contexto dentro del patrón de diseño Strategy.
 *
 * Esta clase mantiene una referencia a una estrategia de cálculo de rutas
 * (EstrategiaRuta). En lugar de implementar el algoritmo directamente,
 * delega la responsabilidad a la estrategia seleccionada.
 *
 * Permite cambiar dinámicamente la forma en que se genera una ruta
 * sin modificar el código del navegador.
 *
 * Ejemplo de uso:
 * Navigator navegador = new Navigator();
 * navegador.setEstrategiaRuta(new RutaCarro());
 * String resultado = navegador.generarRuta("Paraiso", "Centro");
 *
 * Autor: Camila Prada
 */
public class Navigator {

    /**
     * Estrategia utilizada para calcular la ruta.
     * Puede ser cualquier implementación de EstrategiaRuta
     * como RutaCarro, RutaCaminar, RutaBicicleta, etc.
     */
    private EstrategiaRuta estrategiaRuta;

    /**
     * Constructor que permite inicializar el navegador
     * con una estrategia de ruta específica.
     *
     * @param estrategiaRuta estrategia inicial para calcular rutas
     */
    public Navigator(EstrategiaRuta estrategiaRuta) {
        this.estrategiaRuta = estrategiaRuta;
    }

    /**
     * Constructor vacío que permite crear el navegador
     * sin una estrategia inicial.
     * La estrategia puede establecerse posteriormente
     * mediante el método setEstrategiaRuta().
     */
    public Navigator() {
    }

    /**
     * Permite cambiar la estrategia de cálculo de rutas
     * en tiempo de ejecución.
     *
     * @param estrategiaRuta nueva estrategia de ruta
     */
    public void setEstrategiaRuta(EstrategiaRuta estrategiaRuta) {
        this.estrategiaRuta = estrategiaRuta;
    }

    /**
     * Genera una ruta entre un origen y un destino
     * utilizando la estrategia seleccionada.
     *
     * @param origen punto de inicio de la ruta
     * @param destino punto final de la ruta
     * @return descripción de la ruta generada
     */
    public String generarRuta(String origen, String destino){
        return estrategiaRuta.calcularRuta(origen, destino);
    }
}