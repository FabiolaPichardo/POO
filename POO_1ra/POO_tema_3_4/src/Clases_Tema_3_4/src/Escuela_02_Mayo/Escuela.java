
package Escuela_02_Mayo;

/**
 *
 * @author glosa
 */
public class Escuela {
     // # protected (protegido)
    // + publico
    protected int id;
    protected String nombre;
    protected String apellidos;
    protected String edad;
    
    //El constructor es un metodo que se llama igual que la clase

    public Escuela(int id, String nombre, String apellidos, String edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    
    public void asistencia(){
        System.out.println("ASISTENCIA: "+ this.getNombre()+ this.getApellidos()+"!!");
    }
    
}

//Las clases hijas pueden ir en este mismo archivo, pero despues de las llavas de la clase padre ______________________________________________

//     hija heredad de padre
class Alumno extends Escuela{
    // - private (privado)
    private String carrera;
    private String semestre;


    public Alumno(String carrera, String semestre, int id, String nombre, String apellidos, String edad) {
        super(id, nombre, apellidos, edad);
        this.carrera = carrera;
        this.semestre = semestre;
    }
      

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }
    
    
    public int verCalificaciones (){
        System.out.println("Tienes 95 de calificación!!");
        return 95;
    }
    
}

class Profesor extends Escuela{
    private String carrera;
    private String jefatura;

    public Profesor(String carrera, String jefatura, int id, String nombre, String apellidos, String edad) {
        super(id, nombre, apellidos, edad);
        this.carrera = carrera;
        this.jefatura = jefatura;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getJefatura() {
        return jefatura;
    }

    public void setJefatura(String jefatura) {
        this.jefatura = jefatura;
    }

    public void asentarCalificacion(){
        System.out.println("Te dare tu calificacion: 100");
    }
}

class Administrativo extends Escuela{
    private String area;
    private String horario;

    public Administrativo(String area, String horario, int id, String nombre, String apellidos, String edad) {
        super(id, nombre, apellidos, edad);
        this.area = area;
        this.horario = horario;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
    
    
    public void trabajoPendiente(){
        System.out.println("No hay pendientes, zzzzz");
    }
}

