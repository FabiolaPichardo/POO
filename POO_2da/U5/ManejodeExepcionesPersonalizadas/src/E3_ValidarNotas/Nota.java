package E3_ValidarNotas;

public class Nota {
    public void validarNota(double nota) throws NotaInvalidaException{
        System.out.println("Rango permitido: 0 a 10");
        System.out.println("Nota ingresada: " + nota);

        if (nota < 0 || nota > 10){
            throw new NotaInvalidaException(">> Nota Invalida :(");
        }else{
            System.out.println(">> Nota registrada :)");
        }
    }
}
