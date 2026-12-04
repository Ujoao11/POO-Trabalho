package nexar.excecoes;

public class ClienteNaoAutorizadoException extends Exception {
    public ClienteNaoAutorizadoException(String mensagem) {
        super(mensagem);
    }
}
