package nexar.modelo;

import nexar.excecoes.ClienteNaoAutorizadoException;
import nexar.excecoes.EspacoInsuficienteException;
import nexar.excecoes.ItemDuplicadoException;
import nexar.excecoes.ItemNaoEncontradoException;

public class Aluguel {

    public enum Status {
        ABERTO, FINALIZADO
    }

    private Cliente cliente;
    private Espaco espaco;
    private int meses;
    private double valor;
    private Status status;

    public Aluguel(Cliente cliente, Espaco espaco, int meses) throws ClienteNaoAutorizadoException {
        if (!cliente.podeAlugar()) {
            throw new ClienteNaoAutorizadoException("Cliente " + cliente.getNome()
                    + " não pode alugar: possui pendências ou cadastro irregular.");
        }
        if (espaco.isAlugado()) {
            throw new IllegalStateException("O espaço " + espaco.getId() + " já está alugado.");
        }
        this.cliente = cliente;
        this.espaco = espaco;
        this.meses = meses;
        this.valor = espaco.getPrecoMensal() * meses;
        this.status = Status.ABERTO;

        espaco.setAlugado(true);
        cliente.adicionarValorAluguel(valor);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Espaco getEspaco() {
        return espaco;
    }

    public int getMeses() {
        return meses;
    }

    public double getValor() {
        return valor;
    }

    public Status getStatus() {
        return status;
    }

    public void guardarItem(Item item) throws EspacoInsuficienteException, ItemDuplicadoException {
        espaco.guardar(item);
        System.out.println(cliente.getNome() + " guardou " + item.getQuantidade() + " "
                + item.getUnidade() + " de " + item.getNome() + " no espaço " + espaco.getId());
    }

    public void retirarItem(String idItem) throws ItemNaoEncontradoException {
        Item item = espaco.retirar(idItem);
        System.out.println(cliente.getNome() + " retirou " + item.getNome() + " do espaço " + espaco.getId());
    }

    public void encerrar() {
        for (Item item : espaco.retirarTodos()) {
            System.out.println("Devolvido a " + cliente.getNome() + ": " + item.getQuantidade()
                    + " " + item.getUnidade() + " de " + item.getNome());
        }
        espaco.setAlugado(false);
        status = Status.FINALIZADO;
    }

    public void exibirResumo() {
        System.out.printf("Aluguel do espaço %s | %d mês(es) | R$ %.2f | %s%n",
                espaco.getId(), meses, valor, status);
    }
}
