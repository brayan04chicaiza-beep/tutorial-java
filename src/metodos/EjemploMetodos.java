public class EjemploMetodos {
    public static void saludar(String nombre) {
        System.out.println("Hola, " + nombre + "!");
    }
    public static int sumar(int a, int b) { return a + b; }
    public static double sumar(double a, double b) { return a + b; }
    public static void main(String[] args) {
        saludar("Ismael");
        System.out.println(sumar(3, 4));
        System.out.println(sumar(1.5, 2.3));
    }
}
