package nexar.modelo;

public interface Alugar {
    boolean possuiPendenciasFinanceiras();

    boolean temCadastroRegular();

    default boolean podeAlugar() {
        return !possuiPendenciasFinanceiras() && temCadastroRegular();
    }

    double adicionarValorAluguel(double valor);
}
