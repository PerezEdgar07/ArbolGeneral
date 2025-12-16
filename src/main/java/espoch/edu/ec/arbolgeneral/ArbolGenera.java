
package espoch.edu.ec.arbolgeneral;




public class ArbolGenera<E> {
    private Nodo<E> raiz;

    public ArbolGenera() {
        this.raiz = null;
    }

    public Nodo<E> getRaiz() {
        return raiz;
    }
//INSERTAR
    public void insertar(E valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo<E> insertarRec(Nodo<E> actual, E valor) {
        if ( actual == null) return new Nodo<E>(valor);

        if ( valor.equals(actual.valor)) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (valor.equals(actual.valor)) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }
        return  actual;
    }

    
    
}