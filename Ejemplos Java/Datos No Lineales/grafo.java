public class grafo {
    public static void main(String[] args) {
        String[][] conexiones = { {"A","B"}, {"A","C"}, {"B","C"} };

        System.out.println("Conexiones del grafo:");
        for (String[] c : conexiones) {
            System.out.println(c[0] + " -> " + c[1]);
        }
    }
}
