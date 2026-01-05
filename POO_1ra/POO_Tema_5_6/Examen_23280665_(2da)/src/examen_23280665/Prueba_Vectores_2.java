package examen_23280665;

public class Prueba_Vectores_2 {
    public static void main(String[] args) {
       int i;
       Object arr[] = new VectorA[2];
       arr[0] = new  VectorA();
       arr[1] = new Vector_B();
 

       ((VectorA)arr[0]).A();
       ((Vector_B)arr[1]).B();
 
       i=0;           
      
       System.out.println("-------- Vectores --------");     
       
       do{
           System.out.println("arr["+i+"]= "+((VectorA)arr[i]).view());
           i++;
       }while(i < arr.length);
       
       
    }
    
}
