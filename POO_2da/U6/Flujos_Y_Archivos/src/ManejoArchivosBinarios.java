import java.io.*;

public class ManejoArchivosBinarios {
    public static void main(String[] args) {
        String ruta = "archivo.bin";
        try {
            //Escritura binaria
            FileOutputStream fos = new FileOutputStream(ruta);
            DataOutputStream dos = new DataOutputStream(fos);
            dos.writeInt(123);
            dos.writeDouble(45.67);
            dos.close();

            //Lectura binaria
            FileInputStream fis = new FileInputStream(ruta);
            DataInputStream dis = new DataInputStream(fis);
            System.out.println("Entero leido: " + dis.readInt());
            System.out.println("Double leido: " + dis.readDouble());
            dis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
