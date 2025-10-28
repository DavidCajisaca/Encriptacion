package Paquete;

/**
 * @author1 Cajisaca Quiros Dennis David
 * @author2 Gordillo Tenemaza Carlos Antonio
 */
public class AlgoritmoDesplazamiento implements TransformacionGenerica<String, Integer> {

    @Override
    public String ejecutar(String textoOriginal, Integer desplazamiento) {

        System.out.println("ALGORITMO POR DESPLAZAMIENTO\n");
        System.out.println("1- Datos de Entrada");
        System.out.println("Texto Original: "+"''" + textoOriginal + "''");
        System.out.println("Desplazamiento: " + desplazamiento);

        int posiciones = (desplazamiento % 26 + 26) % 26;

        System.out.println("\n2- Proceso\n");
        System.out.println("Letra Original     Desplazamiento(+" + desplazamiento + ")");

        StringBuilder resultado = new StringBuilder();
        char[] caracteres = textoOriginal.toCharArray();

        for (int i = 0; i < caracteres.length; i++) {
            char original = caracteres[i];
            char letraDesplazada;

            if (original >= 'A' && original <= 'Z') {
                letraDesplazada = (char) ('A' + ((original - 'A' - posiciones + 26) % 26));
                System.out.println("     "+ original + "              " + letraDesplazada);

            } else if (original >= 'a' && original <= 'z') {
                letraDesplazada = (char) ('a' + ((original - 'a' - posiciones + 26) % 26));
                System.out.println("     "+ original + "              " + letraDesplazada);

            } else {
                letraDesplazada = original;
                System.out.println("     "+ original + "              " + letraDesplazada);
            }

            resultado.append(letraDesplazada);
        }

        System.out.println("\n3- Salida");
        System.out.println("''"+resultado.toString()+"''");

        return resultado.toString();
    }
}
