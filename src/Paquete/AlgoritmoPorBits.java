package Paquete;

import java.util.ArrayList;
import java.util.List;

/**
 * @author1 Cajisaca Quiros Dennis David
 * @author2 Gordillo Tenemaza Carlos Antonio
 */
public class AlgoritmoPorBits implements TransformacionGenerica<List<String>, String> {

    @Override
    public List<String> ejecutar(List<String> entradaLista, String clave) {
        System.out.println("ALGORITMO POR BIT\n");
        System.out.println("1- Datos de entrada");
        System.out.println("Texto original: " + entradaLista);
        System.out.println("Llave: \"" + clave + "\"");

        StringBuilder claveRepetida = new StringBuilder();
        for (int idx = 0; idx < entradaLista.size(); idx++) {
            claveRepetida.append(clave.charAt(idx % clave.length()));
        }

        List<Character> letrasEntrada = new ArrayList<>();
        List<Integer> asciiEntrada = new ArrayList<>();
        List<String> binarioEntrada = new ArrayList<>();

        List<Character> letrasClave = new ArrayList<>();
        List<Integer> asciiClave = new ArrayList<>();
        List<String> binariosClave = new ArrayList<>();

        List<String> binariosCoincidencia = new ArrayList<>();
        List<Integer> decimalesCoincidencia = new ArrayList<>();

        for (int idx = 0; idx < entradaLista.size(); idx++) {

            char letraOrigin = entradaLista.get(idx).charAt(0);
            int asciiOrigin = (int) letraOrigin;
            String binarioOrigin = String.format("%7s", Integer.toBinaryString(asciiOrigin)).replace(' ', '0');

            char letraKey = claveRepetida.charAt(idx);
            int asciiKey = (int) letraKey;
            String binarioKey = String.format("%7s", Integer.toBinaryString(asciiKey)).replace(' ', '0');

            StringBuilder binCoincidencia = new StringBuilder();
            for (int j = 0; j < 7; j++) {
                char bitA = binarioOrigin.charAt(j);
                char bitB = binarioKey.charAt(j);
                binCoincidencia.append(bitA == bitB ? bitA : '0');
            }
            String binResultado = binCoincidencia.toString();
            int binDecimal = Integer.parseInt(binResultado, 2);

            letrasEntrada.add(letraOrigin);
            asciiEntrada.add(asciiOrigin);
            binarioEntrada.add(binarioOrigin);

            letrasClave.add(letraKey);
            asciiClave.add(asciiKey);
            binariosClave.add(binarioKey);

            binariosCoincidencia.add(binResultado);
            decimalesCoincidencia.add(binDecimal);

        }

        System.out.println("\n2- Proceso\n");

        System.out.println("\nCaracter   ASCII   Binario");
        for (int idx = 0; idx < letrasEntrada.size(); idx++) {
            System.out.printf("   %c       %d      %s%n",
                    letrasEntrada.get(idx),
                    asciiEntrada.get(idx),
                    binarioEntrada.get(idx));
        }
        
        System.out.println("\nCaracter   ASCII   Binario");
        for (int idx = 0; idx < letrasClave.size(); idx++) {
            System.out.printf("   %c       %d      %s%n",
                    letrasClave.get(idx),
                    asciiClave.get(idx),
                    binariosClave.get(idx));
        }

        System.out.println("\nCOINCIDENCIA    RESULTADO");
        for (int idx = 0; idx < binariosCoincidencia.size(); idx++) {
            System.out.printf(" %s           %d%n",
                    binariosCoincidencia.get(idx),
                    decimalesCoincidencia.get(idx));
        }

        System.out.println("\n3- Salida");
        System.out.println(decimalesCoincidencia);

        
        List<String> resultado = new ArrayList<>();
        for (Integer numero : decimalesCoincidencia) {
            resultado.add(String.valueOf(numero));
        }
        return resultado;
    }

}
