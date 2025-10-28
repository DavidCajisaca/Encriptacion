package Paquete;


/**
 * @author1 Cajisaca Quiros Dennis David
 * @author2 Gordillo Tenemaza Carlos Antonio
 */
public class GestorTransformacionGen<T, V> {

    private TransformacionGenerica<T, V> transformacion;

    //constructor
    public GestorTransformacionGen(TransformacionGenerica<T, V> transformacion) {
        this.transformacion = transformacion;
    }

    public T transformar(T dato, V clave) {
        return transformacion.ejecutar(dato, clave);

    }
}
