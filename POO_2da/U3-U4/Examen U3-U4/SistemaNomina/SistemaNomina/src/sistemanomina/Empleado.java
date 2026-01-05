package sistemanomina;

//3. Empleado se hace clase abstracta
public abstract class Empleado {  
    
    //1. Atributos
    protected String nombre;
    protected int idEmpleado;
    protected double salarioBase;
 
    // Constructor
    public Empleado(String nombre, int idEmpleado, double salarioBase) {
        this.nombre = nombre;
        this.idEmpleado = idEmpleado;
        this.salarioBase = salarioBase;
    }
 
    //1. Método abstracto para calcular el salario
    public abstract double calcularSalario();
 
    // Método para obtener datos del empleado
    public String getInfo() {
        return "ID: " + idEmpleado + " | Nombre: " + nombre + " | Salario base: $" + salarioBase +" |";
    }
}
