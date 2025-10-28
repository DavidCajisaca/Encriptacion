package Paquete;

import java.util.ArrayList;
import java.util.List;

/**
 * @author1 Cajisaca Quiros Dennis David
 * @author2 Gordillo Tenemaza Carlos Antonio
 */
public class Inicio {

    public static void main(String[] args) {

        pruebaDesplazamiento();
        System.out.println("\n--------------------------------------------------------------------------------------------------\n");
        pruebaPorBits();

    }

    private static void pruebaDesplazamiento() {
        //Datos de entrada //
        String texto = "HELLO";
        int numDesplaz = 3;
        //

        GestorTransformacionGen<String, Integer> gestor = new GestorTransformacionGen<>(new AlgoritmoDesplazamiento());
        String textoCifrado = gestor.transformar(texto, numDesplaz);
    }

    private static void pruebaPorBits() {
        //Datos de entrada //
        List<String> lista = new ArrayList<>();

        lista.add("M");
        lista.add("e");
        lista.add("l");
        lista.add("i");
        lista.add("o");

        String clavef = "llave";
        //
        GestorTransformacionGen<List<String>, String> gestor = new GestorTransformacionGen<>(new AlgoritmoPorBits());
        List<String> resultado = gestor.transformar(lista, clavef);
    }
}
