public class conjuntos {
    public static void main(String[] args) {
        int[] grupo = {0, 1, 2, 3};

        grupo[2] = grupo[0];

        System.out.println("0 y 2 están en el mismo grupo? " + (grupo[0] == grupo[2])); 
        System.out.println("1 y 3 están en el mismo grupo? " + (grupo[1] == grupo[3])); 
    }
}
