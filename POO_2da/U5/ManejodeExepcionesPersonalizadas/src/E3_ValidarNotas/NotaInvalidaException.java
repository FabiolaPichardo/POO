package E3_ValidarNotas;

public class NotaInvalidaException extends Exception {
    public NotaInvalidaException(String mensaje){
        super(mensaje);
    }
}
