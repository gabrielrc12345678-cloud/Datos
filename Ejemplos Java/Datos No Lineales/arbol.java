class Nodo {
    int valor;
    Nodo izquierdo, derecho;

    Nodo(int valor) {
        this.valor = valor;
    }
}

public class arbol{
    public static void main(String[] args) {
        Nodo raiz = new Nodo(1);
        raiz.izquierdo = new Nodo(2);
        raiz.derecho = new Nodo(3);

        System.out.println("Raíz: " + raiz.valor);
        System.out.println("Hijo izquierdo: " + raiz.izquierdo.valor);
        System.out.println("Hijo derecho: " + raiz.derecho.valor);
    }
}
