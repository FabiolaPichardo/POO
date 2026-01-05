public class Contador {
    private int[] numeros;
    public Contador(int[] numeros) {
        this.numeros = numeros;
    }
    public void contarPositivosYNegativos(){
        int positivos = 0;
        int negativos = 0;

       for (int numero : numeros) {
            if (numero >= 0){
                positivos++;
            }else if (numero < 0){
                negativos++;
            }
        }
        System.out.println("Hay "+positivos+" Positivos y "+negativos+" Negativos");
    }
}
