
package Escuela_02_Mayo;

public class Prueba_Escuela {

    public static void main(String[] args) {
          //crear los objetos
        
      // hija   objeto   = new Hija (parametros)
       Alumno objAlu = new Alumno("TIC's", "tercero", 1,"Julian ", "Hernández", "22");

                
        objAlu.asistencia(); //metodo heredado
        objAlu.verCalificaciones(); //metodo no heredado    
    }
    
}
