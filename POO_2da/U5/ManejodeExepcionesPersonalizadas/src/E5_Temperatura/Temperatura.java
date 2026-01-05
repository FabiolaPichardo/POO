package E5_Temperatura;

public class Temperatura {

    public void verificarTemperatura(int temperatura) throws TemperaturaInvalidaException {
        System.out.println("Rango permitido: -50°C a 50°C");
        System.out.println("Temperatura: "+ temperatura + "°C");

        if (temperatura < -50 || temperatura > 50){
            throw new TemperaturaInvalidaException(">>Temperatura fuera de rango!");
        }else{
            System.out.println(">>Temperatura dentro del rango :)");
        }
    }
}
