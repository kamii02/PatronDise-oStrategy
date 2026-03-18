package org.kami.implementations;

import org.kami.interfaces.EstrategiaRuta;

import java.util.Random;

/**
 * Implementación concreta de la estrategia para calcular rutas
 * utilizando transporte público.
 *
 * Esta clase forma parte del patrón de diseño Strategy y define
 * el comportamiento específico cuando el usuario decide viajar
 * usando transporte público (bus, metro, etc.).
 *
 * La distancia se genera de forma aleatoria para simular diferentes
 * trayectos entre el origen y el destino. El tiempo estimado se calcula
 * en función de la distancia.
 *
 * Esta clase implementa la interfaz EstrategiaRuta, lo que permite que
 * el Navigator pueda utilizarla de manera intercambiable con otras
 * estrategias como RutaCarro, RutaCaminar o RutaBicicleta.
 *
 * Autor: Camila Prada
 */
public class RutaTransportePublico implements EstrategiaRuta {

    /**
     * Calcula una ruta simulada en transporte público entre
     * un origen y un destino.
     *
     * @param origen punto de inicio de la ruta
     * @param destino punto final de la ruta
     * @return descripción de la ruta con distancia y tiempo estimado
     */
    @Override
    public String calcularRuta(String origen, String destino) {

        Random random = new Random();

        // Genera una distancia aleatoria entre 3 y 14 km
        int distancia = random.nextInt(12) + 3;

        // Tiempo estimado proporcional a la distancia
        int tiempo = distancia * 2;

        return "Ruta en transporte público desde " + origen +
                " hasta " + destino +
                ". Distancia: " + distancia +
                " km. Tiempo estimado: " + tiempo + " minutos.";
    }
}