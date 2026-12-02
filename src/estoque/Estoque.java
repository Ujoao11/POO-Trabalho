package estoque;

import itens.Item;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<Item> listaDeItens;

    public Estoque() {
        this.listaDeItens = new ArrayList<>();
    }

    public void adicionarItem(Item item) throws ItemDuplicadoException {
        for (Item existente : listaDeItens) {
            if (existente.getId().equals(item.getId())) {
                throw new ItemDuplicadoException("Já existe um item com o ID " + item.getId()
                        + " no estoque (" + existente.getNome() + ").");
            }
        }
        listaDeItens.add(item);
        System.out.println("Item adicionado ao estoque: " + item.getNome());
    }

    public void removerItem(Item item) {
        if (listaDeItens.remove(item)) {
            System.out.println("Item removido do estoque: " + item.getNome());
        } else {
            System.out.println("Item não encontrado no estoque!");
        }
    }

    public Item buscarPorId(String id) throws ItemNaoEncontradoException {
        for (Item item : listaDeItens) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item " + id + " não encontrado no estoque.");
    }

    public void listarItens() {
        if (listaDeItens.isEmpty()) {
            System.out.println("O estoque está vazio.");
            return;
        }
        System.out.println("ITENS EM ESTOQUE:");
        for (Item item : listaDeItens) {
            item.exibirDetalhes();
            System.out.println("----------------------------");
        }
    }
}
