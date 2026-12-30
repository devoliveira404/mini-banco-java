package exception;

public class ValidacaoClienteException extends RuntimeException {
    public ValidacaoClienteException(String mensagem) {
        super(mensagem);
    }
}
