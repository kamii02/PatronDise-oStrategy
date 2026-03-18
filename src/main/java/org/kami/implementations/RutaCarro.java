package org.kami.implementations;

import org.kami.interfaces.EstrategiaRuta;

import java.util.Random;

/**
 * Implementación concreta de la estrategia para calcular rutas en carro.
 *
 * Esta clase forma parte del patrón de diseño Strategy y define
 * el comportamiento específico para generar rutas cuando el usuario
 * selecciona desplazarse en carro.
 *
 * La distancia se genera de manera aleatoria para simular diferentes
 * trayectos entre el origen y el destino. El tiempo estimado se calcula
 * en función de la distancia recorrida.
 *
 * Esta clase implementa la interfaz EstrategiaRuta, lo que permite que
 * el Navigator utilice esta estrategia de manera intercambiable con
 * otras implementaciones como RutaCaminar, RutaBicicleta o
 * RutaTransportePublico.
 *
 * Autor: Camila Prada
 */
public class RutaCarro implements EstrategiaRuta {

    /**
     * Calcula una ruta simulada en carro entre un origen y un destino.
     *
     * @param origen punto de inicio de la ruta
     * @param destino punto final de la ruta
     * @return descripción de la ruta con distancia y tiempo estimado
     */
    @Override
    public String calcularRuta(String origen, String destino) {

        Random random = new Random();

        // Genera una distancia aleatoria entre 3 y 10 km
        int distancia = random.nextInt(8) + 3;

        // Tiempo estimado proporcional a la distancia
        int tiempo = distancia * 2;

        return "Ruta en carro desde " + origen +
                " hasta " + destino +
                ". Distancia: " + distancia +
                " km. Tiempo estimado: " + tiempo + " minutos.";
    }
}