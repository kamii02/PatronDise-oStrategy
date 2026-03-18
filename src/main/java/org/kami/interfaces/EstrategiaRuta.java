package org.kami.interfaces;

/**
 * Interfaz que define el contrato para las diferentes estrategias
 * de cálculo de rutas dentro del sistema de navegación.
 *
 * Forma parte del patrón de diseño Strategy, permitiendo que
 * diferentes algoritmos de cálculo de rutas se implementen
 * en clases separadas.
 *
 * Las clases que implementen esta interfaz deben proporcionar
 * su propia lógica para calcular una ruta entre un origen
 * y un destino.
 *
 * Ejemplos de implementaciones:
 * - RutaCarro
 * - RutaCaminar
 * - RutaBicicleta
 * - RutaTransportePublico
 *
 * Esto permite que el contexto (Navigator) pueda cambiar
 * dinámicamente la forma de calcular rutas sin modificar
 * su propia implementación.
 *
 * Autor: Camila Prada
 */
public interface EstrategiaRuta {

    /**
     * Método encargado de calcular una ruta entre un punto
     * de origen y un destino.
     *
     * Cada implementación de esta interfaz define su propia
     * forma de calcular la ruta dependiendo del medio de transporte.
     *
     * @param origen punto de inicio del recorrido
     * @param destino punto final del recorrido
     * @return descripción de la ruta calculada
     */
    String calcularRuta(String origen, String destino);
}