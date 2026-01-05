public class Buscador {
    int[] numeros;

    public Buscador(int[] numeros) {
        this.numeros = numeros;
    }

    public void buscarNumero(int n){
        boolean existe = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == n) {
                existe = true;
            }
        } if (!existe) {
            System.out.println(n + " se encuentra: " + existe);
        }
    }
}
