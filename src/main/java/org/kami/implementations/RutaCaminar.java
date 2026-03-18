package org.kami.implementations;

import org.kami.interfaces.EstrategiaRuta;

import java.util.Random;

/**
 * Implementación concreta de la estrategia para calcular rutas caminando.
 *
 * Esta clase forma parte del patrón de diseño Strategy y define el
 * comportamiento específico para generar rutas cuando el usuario
 * decide desplazarse caminando.
 *
 * La distancia se genera de forma aleatoria para simular distintos
 * trayectos entre el origen y el destino. El tiempo estimado se calcula
 * en función de la distancia recorrida.
 *
 * Implementa la interfaz EstrategiaRuta, permitiendo que el Navigator
 * utilice esta estrategia de forma intercambiable con otras como
 * RutaCarro, RutaBicicleta o RutaTransportePublico.
 *
 * Autor: Camila Prada
 */
public class RutaCaminar implements EstrategiaRuta {

    /**
     * Calcula una ruta simulada caminando entre un origen y un destino.
     *
     * @param origen punto de inicio del recorrido
     * @param destino punto final del recorrido
     * @return descripción de la ruta generada con distancia y tiempo estimado
     */
    @Override
    public String calcularRuta(String origen, String destino) {

        Random random = new Random();

        // Genera una distancia aleatoria entre 2 y 16 km
        int distancia = random.nextInt(15) + 2;

        // Tiempo estimado proporcional a la distancia
        int tiempo = distancia * 2;

        return "Ruta caminando desde " + origen +
                " hasta " + destino +
                ". Distancia: " + distancia +
                " km. Tiempo estimado: " + tiempo + " minutos.";
    }
}