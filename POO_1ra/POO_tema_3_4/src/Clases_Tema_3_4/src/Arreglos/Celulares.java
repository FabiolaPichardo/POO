package Arreglos;

/**
 * @author kike
 */
public class Celulares {

    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Celulares() {
    }

    public Celulares(String nombre) {
        this.nombre = nombre;
    }

    public String visualizaNombre() {
        return "Nombre= " + this.nombre + " \n";
    }

}
