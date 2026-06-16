import java.io.*;
public class RegistroNotas {
    public static void main(String[] args) {
        String[] nombres = {"Ana","Luis","Sofia"};
        int[]    notas   = {9, 7, 10};
        try { FileWriter fw = new FileWriter("notas.txt");
              for (int i = 0; i < nombres.length; i++)
                  fw.write(nombres[i] + " - Nota: " + notas[i] + "\n");
              fw.close();
        } catch (IOException e) { e.printStackTrace(); }
        try { BufferedReader br = new BufferedReader(new FileReader("notas.txt"));
              String l; while ((l = br.readLine()) != null) System.out.println(l);
              br.close();
        } catch (IOException e) { e.printStackTrace(); }
    }
}
