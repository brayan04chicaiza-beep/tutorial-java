public class EjemploCiclos {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Numero: " + i);
        }
        int contador = 0;
        while (contador < 3) {
            System.out.println("Vuelta: " + contador);
            contador++;
        }
        int x = 10;
        do {
            System.out.println("Esto siempre se ejecuta");
            x++;
        } while (x < 5);
    }
}
