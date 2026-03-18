package org.kami;

import org.kami.ColorsConsola.ColoresRGB;
import org.kami.context.Navigator;
import org.kami.factory.RutaFactory;
import org.kami.implementations.RutaBicicleta;
import org.kami.implementations.RutaCaminar;
import org.kami.implementations.RutaCarro;
import org.kami.implementations.RutaTransportePublico;
import org.kami.interfaces.EstrategiaRuta;

import java.util.Scanner;

/**
 * Clase principal del sistema de navegación.
 *
 * Esta clase actúa como el cliente dentro del patrón Strategy.
 * Se encarga de interactuar con el usuario mediante la consola,
 * permitiendo seleccionar el tipo de ruta que desea generar.
 *
 * Dependiendo de la opción elegida, se utiliza la clase RutaFactory
 * para crear la estrategia correspondiente y se delega el cálculo
 * de la ruta al Navigator.
 *
 * También se permite visualizar todas las rutas disponibles y
 * se utilizan colores en consola para mejorar la experiencia visual.
 *
 * El flujo principal del programa es:
 * Usuario -> Selecciona tipo de ruta -> Factory crea estrategia ->
 * Navigator ejecuta estrategia -> Se muestra la ruta calculada.
 *
 * Autor: Camila Prada
 */
public class Main {

    /**
     * Método principal que inicia la ejecución del programa.
     * Controla el menú interactivo del navegador de rutas
     * y permite seleccionar diferentes estrategias de cálculo.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Navigator navegador = new Navigator();

        int opcion;

        do {

            System.out.println(ColoresRGB.CIAN + "Seleccione tipo de ruta:" + ColoresRGB.RESET);

            System.out.println(ColoresRGB.AZUL + "1. Carro" + ColoresRGB.RESET);
            System.out.println(ColoresRGB.VERDE + "2. Caminar" + ColoresRGB.RESET);
            System.out.println(ColoresRGB.AMARILLO + "3. Transporte público" + ColoresRGB.RESET);
            System.out.println(ColoresRGB.MORADO + "4. Bicicleta" + ColoresRGB.RESET);
            System.out.println(ColoresRGB.CIAN + "5. Ver todas las rutas" + ColoresRGB.RESET);
            System.out.println(ColoresRGB.ROJO + "0. Salir" + ColoresRGB.RESET);

            opcion = scanner.nextInt();
            scanner.nextLine();

            if(opcion == 0){
                System.out.println(
                        ColoresRGB.ROJO + "Saliendo del navegador..." + ColoresRGB.RESET
                );
                break;
            }

            if(opcion < 0 || opcion > 5){
                System.out.println(ColoresRGB.AMARILLO + "Opción inválida" + ColoresRGB.RESET);
                continue;
            }

            System.out.println(ColoresRGB.CIAN + "Ingrese origen:" + ColoresRGB.RESET);
            String origen = scanner.nextLine();

            System.out.println(ColoresRGB.CIAN + "Ingrese destino:" + ColoresRGB.RESET);
            String destino = scanner.nextLine();

            if(opcion == 5){

                EstrategiaRuta[] rutas = {
                        new RutaCarro(),
                        new RutaCaminar(),
                        new RutaTransportePublico(),
                        new RutaBicicleta()
                };

                for(EstrategiaRuta ruta : rutas){
                    navegador.setEstrategiaRuta(ruta);
                    System.out.println(
                            ColoresRGB.VERDE + navegador.generarRuta(origen, destino) + ColoresRGB.RESET
                    );
                }

            } else {

                EstrategiaRuta estrategia = RutaFactory.crearRuta(opcion);

                if(estrategia == null){
                    System.out.println(ColoresRGB.MORADO + "Opción inválida" + ColoresRGB.RESET);
                    continue;
                }

                navegador.setEstrategiaRuta(estrategia);

                System.out.println(
                        ColoresRGB.AZUL + navegador.generarRuta(origen, destino) + ColoresRGB.RESET
                );
            }

        } while(opcion != 0);

        scanner.close();
    }
}