import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        System.out.println();
        System.out.println("====== BIENVENIDO A ADIVINA LA PALABRA ======");
        String ruta = "palabras.txt";

        try {
            FileWriter writer = new FileWriter(ruta);
            writer.write("rojo\nnaranja\namarillo\nmuerte\nojos\ninvierno");
            writer.close();

            FileReader reader = new FileReader("palabras.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        List<String> palabras = leerPalabrasDesdeArchivo("palabras.txt");
        String palabraSecreta = seleccionarPalabraAleatoria(palabras);
        jugarAdivinaPalabra(palabraSecreta);
    }


    public static List<String> leerPalabrasDesdeArchivo(String nombreArchivo) {
        List<String> palabras = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                palabras.add(linea.trim());
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return palabras;
    }

    public static String seleccionarPalabraAleatoria(List<String> palabras) {
        Random random = new Random();
        int indice = random.nextInt(palabras.size());
        return palabras.get(indice);
    }

    public static void jugarAdivinaPalabra(String palabraSecreta) {
        Scanner leer = new Scanner(System.in);
        int intentos = 6;
        StringBuilder progreso = new StringBuilder("_".repeat(palabraSecreta.length()));

        while (intentos > 0 && progreso.toString().contains("_")) {
            System.out.println("Palabra: " + progreso);
            System.out.println("Intentos: " + intentos);
            System.out.print("Adivina una letra: ");
            char letra = leer.nextLine().toLowerCase().charAt(0);

            boolean acierto = false;
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra) {
                    progreso.setCharAt(i, letra);
                    acierto = true;
                }
            }
            if (!acierto) {
                intentos--;
                System.out.println("Letra incorrecta.");
            }
            System.out.println();
        }
        if (progreso.toString().equals(palabraSecreta)) {
            System.out.println("¡Felicidades! Adivinaste la palabra: " + palabraSecreta);
        } else {
            System.out.println("Lo siento, no adivinaste la palabra. Era: " + palabraSecreta);
        }
        leer.close();
    }
}
