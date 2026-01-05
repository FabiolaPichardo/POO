package examen_23280665;

public class Prueba_Vectores {

    
    public static void main(String[] args) {
        
        int i;
                
        //INGRESAR VALORES:
        Vector1 array[] = {new Vector1(400), new Vector1(300),
        new Vector1(200), new Vector1(100)};      
        
        Vectores_din<Vector1> objVector1 = new Vectores_din<Vector1>(2, 2);
        objVector1.verInfo();
        
        
        Vectores_din<Vector2> objVector2 = new Vectores_din<Vector2>(2, 2);
        objVector2.verInfo();
        
        
        //MOSTRAR VECTORES:
        System.out.println("_________________________________");
        System.out.println("Ver vectores: ");
        for(i = 0; i < array.length; i++)
        {
            System.out.println(array[i].verVector1());
        }
    }  
}
