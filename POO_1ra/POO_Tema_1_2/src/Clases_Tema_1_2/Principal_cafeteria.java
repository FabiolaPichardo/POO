package tema_1_2;

/**
 *
 * @author kike
 */
public class Principal_cafeteria {

    public static void main(String[] args) {
        // TODO code application logic here
        //declaramos el onjeto y lo creamos
        int cap;
        Cafeteria objCafe = new Cafeteria();
        objCafe.llenarCafetera();
        cap = objCafe.servirTaza(250);
        cap = objCafe.servirTaza(250);
        cap = objCafe.servirTaza(250);
        cap = objCafe.servirTaza(250);
        System.out.println("Despues de servir una taza, la cafetera le queda: "+ cap+" ml");
      if(cap == 0)
          objCafe.llenarCafetera();
        cap = objCafe.servirTaza(250);
        cap = objCafe.servirTaza(250);
       System.out.println("Despues de servir una taza, la cafetera le queda: "+ cap+" ml");        
      objCafe.vaciarCafetera();
    }
    
}
