public class EjemploArreglos {
    public static void main(String[] args) {
        int[] notas = {8, 9, 7, 10, 6};
        for (int nota : notas) System.out.println("Nota: " + nota);
        double suma = 0;
        for (int n : notas) suma += n;
        System.out.println("Promedio: " + (suma / notas.length));
        int[][] tabla = {{1,2,3},{4,5,6},{7,8,9}};
        for (int[] fila : tabla) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }
    }
}
