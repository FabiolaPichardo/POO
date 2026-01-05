package sistemanomina;

//5. Implementar la interfaz Bonificable
public class EmpleadoTiempoCompleto extends Empleado implements Bonificable {
    
    public EmpleadoTiempoCompleto(String nombre, int idEmpleado, double salarioBase) {
        super(nombre, idEmpleado, salarioBase);
        //2. EmpleadoTiempoCompleto ya tiene un sueldo establecido
    }
 
    //3. Implementar el método calcularSalario obligatoriamente
    @Override
    public double calcularSalario() {
        return salarioBase;
    }
 
    //4. Implementar método aplicarBono (Solo los empleados de tiempo completo reciben bonos)
    @Override
    public double aplicarBono() {
        //5. El bono será del 10% del salario base
        return salarioBase * 0.1;  
    }
}
