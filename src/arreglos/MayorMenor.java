public class MayorMenor {
    public static void main(String[] args) {
        int[] numeros = {15, 3, 42, 8, 27, 1};
        int mayor = numeros[0], menor = numeros[0];
        for (int n : numeros) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }
}
