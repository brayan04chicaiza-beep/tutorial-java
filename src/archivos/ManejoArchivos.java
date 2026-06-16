import java.io.*;
public class ManejoArchivos {
    public static void escribir(String nombre, String contenido) {
        try { FileWriter fw = new FileWriter(nombre); fw.write(contenido); fw.close();
              System.out.println("Guardado!");
        } catch (IOException e) { System.out.println("Error: " + e.getMessage()); }
    }
    public static void leer(String nombre) {
        try { BufferedReader br = new BufferedReader(new FileReader(nombre));
              String l; while ((l = br.readLine()) != null) System.out.println(l);
              br.close();
        } catch (IOException e) { System.out.println("Error: " + e.getMessage()); }
    }
    public static void main(String[] args) {
        escribir("datos.txt", "Hola desde Java!\nSegunda linea.");
        leer("datos.txt");
    }
}
