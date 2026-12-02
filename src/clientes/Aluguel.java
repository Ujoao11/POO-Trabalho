package clientes;

import estoque.Estoque;
import estoque.ItemNaoEncontradoException;
import itens.EstoqueInsuficienteException;
import itens.Item;

import java.util.ArrayList;
import java.util.List;

public class Aluguel {

    public enum Status {
        ABERTO, FINALIZADO
    }

    // Composição: LinhaAluguel só existe dentro de um Aluguel
    private static class LinhaAluguel {
        private final Item item;
        private final int quantidade;

        private LinhaAluguel(Item item, int quantidade) {
            this.item = item;
            this.quantidade = quantidade;
        }
    }

    private final Cliente cliente;
    private final List<LinhaAluguel> linhas;
    private Status status;
    private double total;

    public Aluguel(Cliente cliente) {
        this.cliente = cliente;
        this.linhas = new ArrayList<>();
        this.status = Status.ABERTO;
        this.total = 0;
    }

    public Status getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }

    public void alugarItem(Estoque estoque, String idItem, int quantidade)
            throws ClienteNaoAutorizadoException, EstoqueInsuficienteException, ItemNaoEncontradoException {
        if (status == Status.FINALIZADO) {
            throw new IllegalStateException("Este aluguel já foi finalizado e não aceita novos itens.");
        }
        if (!cliente.podeAlugar()) {
            throw new ClienteNaoAutorizadoException("Cliente " + cliente.getNome()
                    + " não pode alugar: possui pendências ou cadastro irregular.");
        }

        Item item = estoque.buscarPorId(idItem);
        item.removerQuantidade(quantidade);

        double subtotal = item.getPrecoUnitario() * quantidade;
        linhas.add(new LinhaAluguel(item, quantidade));
        total += subtotal;
        cliente.adicionarValorAluguel(subtotal);

        System.out.printf("%s alugou %d %s de %s (R$ %.2f)%n", cliente.getNome(), quantidade,
                item.getUnidade(), item.getNome(), subtotal);
    }

    public void devolverTudo() {
        if (status == Status.FINALIZADO) {
            System.out.println("Este aluguel já foi finalizado.");
            return;
        }
        for (LinhaAluguel linha : linhas) {
            linha.item.adicionarQuantidade(linha.quantidade);
            System.out.println("Devolvido: " + linha.quantidade + " " + linha.item.getUnidade()
                    + " de " + linha.item.getNome());
        }
        linhas.clear();
        status = Status.FINALIZADO;
    }
}
