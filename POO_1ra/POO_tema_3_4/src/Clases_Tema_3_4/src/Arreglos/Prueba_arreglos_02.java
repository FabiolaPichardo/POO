package Arreglos;

public class Prueba_arreglos_02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int i;
        Coches array[] = {new Coches("HACHT-BACK"), new Coches("SEDAN"),
        new Coches("SV"), new Coches("DEPORTIVO")};
        
        Arreglos_02<Coches> objCoches = new Arreglos_02<Coches>(3, array);
        objCoches.mostrarInfo();
        
        Arreglos_02<Celulares> objCel = new Arreglos_02<Celulares>(3, 3);
        objCel.mostrarInfo();
        
        System.out.println("VisualizaModelo: \n");
        for(i = 0; i < array.length; i++)
        {
            System.out.println(array[i].visualizaModelo());
        }
        
        

    }
    
}
