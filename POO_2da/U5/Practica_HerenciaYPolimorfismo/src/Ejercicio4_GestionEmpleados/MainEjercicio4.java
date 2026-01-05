package Ejercicio4_GestionEmpleados;

public class MainEjercicio4 {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Juan Perez", 560.00);
        Empleado gerente = new Gerente("Pedro Paramo", 1050.00, "IT");
        System.out.println();
        System.out.println("--- GESTION DE EMPLEADOS");
        System.out.println(">>Gerente: ");
        gerente.mostrarInfo();
        System.out.println(">>Empleado: ");
        empleado.mostrarInfo();
    }
}
