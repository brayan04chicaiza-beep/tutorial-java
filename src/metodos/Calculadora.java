public class Calculadora {
    public static double sumar(double a, double b)       { return a + b; }
    public static double restar(double a, double b)      { return a - b; }
    public static double multiplicar(double a, double b) { return a * b; }
    public static double dividir(double a, double b) {
        if (b == 0) { System.out.println("Error: division entre 0"); return 0; }
        return a / b;
    }
    public static void main(String[] args) {
        System.out.println(sumar(10, 5));
        System.out.println(restar(10, 5));
        System.out.println(multiplicar(4, 3));
        System.out.println(dividir(15, 3));
    }
}
