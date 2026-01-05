package sistemanomina;

public class EmpleadoPorHoras extends Empleado {
    
    private int horasTrabajadas;
    private double pagoPorHora;
 
    public EmpleadoPorHoras(String nombre, int idEmpleado, double salarioBase, int horasTrabajadas, double pagoPorHora) {
        super(nombre, idEmpleado, salarioBase);
        //2. EmpleadoPorHoras calcula su salario por horas trabajadas
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }
 
    //3. Implementar el método calcularSalario obligatoriamente
    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }
    
}
