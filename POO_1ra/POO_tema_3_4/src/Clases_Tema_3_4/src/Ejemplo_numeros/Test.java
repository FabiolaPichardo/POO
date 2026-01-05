package ejemplo;

public class Test {
    public void asignaArr(int[] z, int num, int a )
    {
        z[a]=num;
    }
    
    public void obtenArr(int[] z)
    {
       int a=0; //indice en cero
        while(a < z.length){
          System.out.println("arreglo["+a+"] = "+z[a]);
          a++;
        }
    }
}
