import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ManejoArchivosTexto {
    public static void main(String[] args) {
        String ruta = "archivo.txt";
        try{
            //Escritura en el archivo
            FileWriter writer = new FileWriter(ruta);
            writer.write("Hola, este es un archivo de texto.\nSegunda linea");
            writer.close();

            //Lectura del archivo
            FileReader reader = new FileReader("archivo.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            String linea;
            while((linea = bufferedReader.readLine()) !=null){
                System.out.println(linea);
            }
            bufferedReader.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}