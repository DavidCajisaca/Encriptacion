package Paquete;

/**
 * @author1 Cajisaca Quiros Dennis David
 * @author2 Gordillo Tenemaza Carlos Antonio
 */
public interface TransformacionGenerica<T, V> {

    T ejecutar(T dato, V clave);
}
