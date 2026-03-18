package org.kami.factory;

import org.kami.implementations.RutaBicicleta;
import org.kami.implementations.RutaCaminar;
import org.kami.implementations.RutaCarro;
import org.kami.implementations.RutaTransportePublico;
import org.kami.interfaces.EstrategiaRuta;

/**
 * Clase fábrica encargada de crear las diferentes estrategias
 * de cálculo de rutas según la opción seleccionada por el usuario.
 *
 * Implementa el patrón Factory para centralizar la creación
 * de objetos que implementan la interfaz EstrategiaRuta.
 *
 * De esta forma el cliente (por ejemplo el Main) no necesita
 * conocer las clases concretas que se están instanciando,
 * manteniendo el código desacoplado y fácil de mantener.
 *
 * Esta clase trabaja junto al patrón Strategy utilizado
 * en el sistema de navegación.
 *
 * Autor: Camila Prada
 */
public class RutaFactory {

    /**
     * Crea una estrategia de ruta según la opción elegida por el usuario.
     *
     * @param opcion número que representa el tipo de ruta deseada
     *              1 = Carro
     *              2 = Caminar
     *              3 = Transporte público
     *              4 = Bicicleta
     *
     * @return una implementación de EstrategiaRuta correspondiente
     *         a la opción seleccionada o null si la opción no es válida
     */
    public static EstrategiaRuta crearRuta(int opcion){

        if(opcion == 1) return new RutaCarro();
        if(opcion == 2) return new RutaCaminar();
        if(opcion == 3) return new RutaTransportePublico();
        if(opcion == 4) return new RutaBicicleta();

        return null;
    }
}