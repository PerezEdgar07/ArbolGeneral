

package espoch.edu.ec.arbolgeneral;


public class ArbolGeneral {

    public static void main(String[] args) {
        ArbolGenera<Integer> arbol = new ArbolGenera<>();
        arbol.insertar(10);
        
        System.out.println(arbol.toString());
        
    }
}
