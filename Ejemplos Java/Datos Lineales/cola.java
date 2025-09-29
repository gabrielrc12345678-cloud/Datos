import java.util.LinkedList;
import java.util.Queue;

public class cola {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();


        cola.offer("Persona 1");
        cola.offer("Persona 2");
        cola.offer("Persona 3");

        System.out.println("Ejemplo de Queue:");
        while (!cola.isEmpty()) {
        
            System.out.println("Atendiendo: " + cola.poll());
        }
    }
}
