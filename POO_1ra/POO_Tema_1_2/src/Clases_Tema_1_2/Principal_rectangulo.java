package Clases_Tema_1_2;

public class Principal_rectangulo {

    public static void main(String[] args) {
        // declarar los objetos para accesar a los metodos del rectangulo
        Rectangulo objCoord = new Rectangulo();
        Rectangulo objBA= new Rectangulo();
        double superficie;
        //crearlos
        //                                           O        F
        objCoord = new Rectangulo(0, 0, 15,30);
        superficie = objCoord.superficie();
        System.out.println("La superficie del rectangulo con coord es:  " + superficie);
       
        //                                       A  B
         objBA = new Rectangulo(16,25);
        superficie = objBA.superficie();
        System.out.println("La superficie del rectangulo con Base y Altura es:  " + superficie);       
    }
    
}
