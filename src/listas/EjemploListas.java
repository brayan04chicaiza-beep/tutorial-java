import java.util.ArrayList;
public class EjemploListas {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Manzana"); frutas.add("Banana"); frutas.add("Naranja");
        System.out.println("Total: " + frutas.size());
        System.out.println(frutas.get(0));
        frutas.remove("Banana");
        for (String f : frutas) System.out.println("Fruta: " + f);
        System.out.println(frutas.contains("Naranja"));
    }
}
