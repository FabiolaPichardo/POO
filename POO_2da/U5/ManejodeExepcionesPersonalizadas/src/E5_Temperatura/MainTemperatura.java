package E5_Temperatura;

public class MainTemperatura {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("====== TEMPERATURA ======");

        //CASO INVALIDO
        try {
            Temperatura temp1 = new Temperatura();
            temp1.verificarTemperatura(60);
        } catch (TemperaturaInvalidaException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        //CASO VÁLIDO
        try {
            Temperatura temp2 = new Temperatura();
            temp2.verificarTemperatura(21);
        } catch (TemperaturaInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
