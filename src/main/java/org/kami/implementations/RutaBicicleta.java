package org.kami.implementations;

import org.kami.interfaces.EstrategiaRuta;

import java.util.Random;

/**
 * Implementación concreta de la estrategia para calcular rutas en bicicleta.
 *
 * Esta clase forma parte del patrón de diseño Strategy y proporciona
 * una forma específica de calcular una ruta cuando el usuario elige
 * desplazarse en bicicleta.
 *
 * La distancia se genera de forma aleatoria para simular diferentes
 * trayectos entre el origen y el destino. El tiempo estimado se calcula
 * en función de la distancia.
 *
 * Implementa la interfaz EstrategiaRuta, lo que permite que el
 * Navigator pueda utilizar esta estrategia de forma intercambiable
 * con otras como RutaCarro, RutaCaminar o RutaTransportePublico.
 *
 * Autor: Camila Prada
 */
public class RutaBicicleta implements EstrategiaRuta {

    /**
     * Calcula una ruta simulada en bicicleta entre un origen y un destino.
     *
     * @param origen punto de partida de la ruta
     * @param destino punto final de la ruta
     * @return descripción de la ruta con distancia y tiempo estimado
     */
    @Override
    public String calcularRuta(String origen, String destino) {

        Random random = new Random();

        // Genera una distancia aleatoria entre 3 y 12 km
        int distancia = random.nextInt(10) + 3;

        // Tiempo estimado proporcional a la distancia
        int tiempo = distancia * 2;

        return "Ruta en bicicleta desde " + origen +
                " hasta " + destino +
                ". Distancia: " + distancia +
                " km. Tiempo estimado: " + tiempo + " minutos.";
    }
}