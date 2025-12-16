
package espoch.edu.ec.arbolgeneral;


public class Nodo<E> {
public E valor;
    public Nodo<E> izquierdo;
    public Nodo<E> derecho;

    public Nodo(E valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }
    
}
