import java.util.LinkedList;

public class Linked {
    public static void main(String[] args) {
        LinkedList<String> nombres = new LinkedList<>();

       nombres.add("Tomas");
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Pedro");
        nombres.add("Simon");

        System.out.println("Nombres:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}

