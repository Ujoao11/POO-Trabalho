package clientes;

public interface Alugar {
    boolean possuiPendenciasFinanceiras();

    boolean temCadastroRegular();

    default boolean podeAlugar() {
        return !possuiPendenciasFinanceiras() && temCadastroRegular();
    }

    double AdicionarValorAluguel(double valor);
}
