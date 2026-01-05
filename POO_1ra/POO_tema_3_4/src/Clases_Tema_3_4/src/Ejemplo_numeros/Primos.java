package ejemplo;

public class Primos {

    public static void main(String[] args) {
        int divi = 2, divid = 2, c = 0, primo = 0;
        //declaro y asigno un arreglo de 5 posiciones
        int z[] = new int[5];
        int a=0; //indice
        //objeto a la clase Test
        Test objTest = new Test();
        do {
            for (divi = 2; divi <= divid; divi++) {
                if ((divid % divi) == 0) {
                    c++;
                }
            }
            if (c < 2) {
                // System.out.println("primo:" + divid);
                //z[a]=divid;  a++;
                objTest.asignaArr(z, divid, a);
                primo++;
                a++;
            }
            c = 0;
            divid++;

        } while (primo < 5);
        
        //ciclo para obtener los datos del arreglo
        /*a=0; //indice en cero
        while(a < z.length){
          System.out.println("z["+a+"] = "+z[a]);
          a++;
        }*/
        
       objTest.obtenArr(z);

    }
    
    public static void setArreglo(int[] x, int num, int a)
    {
         x[a]=num;
    }
    
    public static void getArreglo(int[] g)
    {
       int a=0; //indice en cero
        while(a < g.length){
          System.out.println("arreglo["+a+"] = "+g[a]);
          a++;
        }
    }

}
