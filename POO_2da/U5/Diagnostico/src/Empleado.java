public class Empleado {
    private String nombre;
    private int edad;
    private double salario;

    public Empleado() {}
    /**
     *
     * @param nombre
     * @param edad
     * @param salario
     */
    public Empleado(String nombre, int edad, double salario) {
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
    }
    //Métodos get y set para cada atributo
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String name) {
        nombre = name;
        //this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + getEdad());
        System.out.println("Salario: $" + getSalario());
    }
}