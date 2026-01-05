package tema_1_2;

import java.io.*;

public class Archivo {

    FileInputStream arch = null;

    public void leer() {
        String nombre = "C:\\texto.tx";
        try {
            File a = new File(nombre);
            arch = new FileInputStream(a);
        } catch (IOException error) {
            //manejo de errores 
            System.err.println("Error al intentar abrir el archivo " + nombre);
            System.err.printf("\n%s \n", error.getMessage());
            //error.printStackTrace();
            StackTraceElement[] eR = error.getStackTrace();
            System.err.println("Clase\t\tArchivo\t\tLinea\tMétodo");
            for (StackTraceElement e : eR) {
                System.err.printf("%s\t", e.getClassName());
                System.err.printf("%s\t", e.getFileName());
                System.err.printf("%s\t", e.getLineNumber());
                System.err.printf("%s\n", e.getMethodName());
            }
        }
        finally{
            System.out.println("Este apartado SIEMPRE LO MOSTRARA");
            try{
                if(arch != null)
                    arch.close();
            }
            catch(IOException e)
            {
                System.err.printf("%s \n\n", e.getMessage());
            }
            
            
        }
    }

}
