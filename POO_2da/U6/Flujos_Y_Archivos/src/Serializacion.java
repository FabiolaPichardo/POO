import java.io.*;

public class Serializacion {
    public static void main(String[] args) {
        String ruta = "persona.ser";

        //Serializacion
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))){
            Persona p = new Persona("Peter", 25);
            oos.writeObject(p);
            System.out.println("Objeto serializado: " + p);
        }catch (IOException e){
            e.printStackTrace();
        }

        //Deserializacion
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))){
            Persona p = (Persona) ois.readObject();
            System.out.println("Objeto deserializado: " + p);
        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}
