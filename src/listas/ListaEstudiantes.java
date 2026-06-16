import java.util.ArrayList;
public class ListaEstudiantes {
    public static void main(String[] args) {
        ArrayList<String> e = new ArrayList<>();
        e.add("Ana"); e.add("Carlos"); e.add("Diego"); e.add("Elena");
        e.remove(2);
        System.out.println("Estudiantes restantes:");
        for (String s : e) System.out.println("- " + s);
    }
}
