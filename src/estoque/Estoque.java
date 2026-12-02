package estoque;

import itens.Item;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<Item> listaDeItens;

    public Estoque() {
        this.listaDeItens = new ArrayList<>();
    }

    public void addItem(Item item) {
        listaDeItens.add(item);
        System.out.println("Item adicionado ao estoque!");
    }

    public void removerItem(Item item) {
        if (listaDeItens.remove(item)) {
            System.out.println("Item removido do estoque!");
        } else {
            System.out.println("Item não encontrado no estoque!");
        }
    }

    public void varrerVetor() {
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
