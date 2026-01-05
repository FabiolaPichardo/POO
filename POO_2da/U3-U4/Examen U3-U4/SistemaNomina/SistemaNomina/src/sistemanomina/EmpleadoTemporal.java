package sistemanomina;

public class EmpleadoTemporal extends Empleado{
   
    private int proyectosCompletados;
    private double pagoPorProyecto;
 
    public EmpleadoTemporal(String nombre, int idEmpleado, double salarioBase, int proyectosCompletados, double pagoPorProyecto) {
        super(nombre, idEmpleado, salarioBase);
        //2. EmpleadoTemporal calcula su salario por proyectos
        this.proyectosCompletados = proyectosCompletados;
        this.pagoPorProyecto = pagoPorProyecto;
    }
 
    //3. Implementar el método calcularSalario obligatoriamente
    @Override
    public double calcularSalario() {
        return proyectosCompletados * pagoPorProyecto;
    }
}
