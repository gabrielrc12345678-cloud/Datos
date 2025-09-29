public class Array {
    public static void main(String[] args) {
        String[] nombres = {"Tomas","Gerardo","Moises","Jacob","Rene"};

        System.out.println("Ejemplo de Array:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Nombre " + (i+1) + ": " + nombres[i]);
        }
    }
}
