package Ejercicio4_GestionEmpleados;

public class Gerente extends Empleado{
    protected String departamento;

    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario);
        this.departamento = departamento;
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Departamento: " + this.departamento);
    }
}
