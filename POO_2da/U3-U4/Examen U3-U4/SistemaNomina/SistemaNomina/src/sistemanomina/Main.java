package sistemanomina;
import java.util.ArrayList; 

public class Main {
    public static void main(String[] args) {
        double salarioTotal = 0;
        
        //6. Crear una lista de empleados
        ArrayList<Empleado> empleados = new ArrayList<>();
 
        //6. Añadir empleados a la lista
        empleados.add(new EmpleadoTiempoCompleto("Miriam Flores Lara", 1, 1500)); //Tiene un salario fijo de $1500
        empleados.add(new EmpleadoPorHoras("Fatima Hernandez", 2, 0, 40, 35));  // Trabaja 40 horas, le pagan $35 por hora
        empleados.add(new EmpleadoTemporal("Fabiola Pichardo", 3, 0, 3, 500));  // Hizo 3 proyectos, le pagan $500 por proyecto
        empleados.add(new EmpleadoTiempoCompleto("Juan Gabriel", 4, 1750)); //Tiene un salario fijo de $1750
        empleados.add(new EmpleadoPorHoras("Guillermo Delgado", 5, 0, 50, 25));  // Trabaja 50 horas, le pagan $25 por hora
        empleados.add(new EmpleadoTemporal("Enrique Arevalo", 6, 0, 2, 380));  // Hizo 2 proyectos, le pagan $380 por proyecto
        empleados.add(new EmpleadoTiempoCompleto("Jose Jose", 7, 200)); //Tiene un salario fijo de $2000
        empleados.add(new EmpleadoPorHoras("Alejandra Contreras", 8, 0, 40, 15));  // Trabaja 40 horas, le pagan $15 por hora
        empleados.add(new EmpleadoTemporal("Gloria Campos", 9, 0, 5, 300));  // Hizo 5 proyectos, le pagan $300 por proyecto
        empleados.add(new EmpleadoTiempoCompleto("Carlos Huerta", 10, 1900)); //Tiene un salario fijo de $1900
        empleados.add(new EmpleadoPorHoras("Perla Torres Reyes",11, 0, 41, 20));  // Trabaja 41 horas, le pagan $20 por hora
        empleados.add(new EmpleadoTemporal("Fernanda Gonzalez", 12, 0, 2, 450));  // Hizo 4 proyectos, le pagan $450 por proyecto
        
        System.out.println("===================== REPORTE DE SALARIOS DE LA EMPRESA X ========================");
        System.out.println("");
        System.out.println(">> Salarios de los empleados: ");
        System.out.println("NOTA: Empleados con Salario base de $0.0 NO son Empleados de Tiempo Completo");
        System.out.println("");
        
        for (Empleado emp : empleados) {
            //recorrer la lista de empleados y calcular el salario de cada uno
            double salario = emp.calcularSalario();
            System.out.println("- " + emp.getInfo() + "| Salario: $" + salario);
 
            // Si es bonificable (empleado de tiempo completo), agregar el bono
            if (emp instanceof Bonificable) {
                double bono = ((Bonificable) emp).aplicarBono();
                System.out.println("  Bono aplicado: $" + bono);
                salario += bono;
            }
            //6. Calcular el salario total de la empresa
            salarioTotal += salario;
        }
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("");
        System.out.println(">> Salario total de la empresa: $" + salarioTotal);
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println();
    }
    
}
