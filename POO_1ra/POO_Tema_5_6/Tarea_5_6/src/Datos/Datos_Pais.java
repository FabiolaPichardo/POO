package Datos;
import java.util.ArrayList;
/**
 *
 * @author glosa
 */
public class Datos_Pais {
     private ArrayList<String> paises;

    public Datos_Pais() {
        paises = new ArrayList<>();
    }

    public void guardarPais(String pais) {
        paises.add(pais);
    }

     public boolean existePais(String pais) {
        return paises.contains(pais);
    }
     
    public ArrayList<String> obtenerPaises() {
        return paises;
    }
}
