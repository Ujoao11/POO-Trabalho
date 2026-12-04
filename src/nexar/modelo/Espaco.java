package nexar.modelo;

import java.util.ArrayList;
import java.util.List;

import nexar.excecoes.EspacoInsuficienteException;
import nexar.excecoes.ItemDuplicadoException;
import nexar.excecoes.ItemNaoEncontradoException;

public class Espaco {
    private String id;
    private double capacidade;
    private double precoMensal;
    private boolean alugado;
    private List<Item> itens;

    public Espaco(String id, double capacidade, double precoMensal) {
        this.id = id;
        this.capacidade = capacidade;
        this.precoMensal = precoMensal;
        this.alugado = false;
        this.itens = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public double getPrecoMensal() {
        return precoMensal;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public double getVolumeLivre() {
        double ocupado = 0;
        for (Item item : itens) {
            ocupado += item.getVolume();
        }
        return capacidade - ocupado;
    }

    public void guardar(Item item) throws EspacoInsuficienteException, ItemDuplicadoException {
        for (Item existente : itens) {
            if (existente.getId().equals(item.getId())) {
                throw new ItemDuplicadoException("Já existe um item com o ID " + item.getId()
                        + " no espaço " + id + ".");
            }
        }
        if (item.getVolume() > getVolumeLivre()) {
            throw new EspacoInsuficienteException(String.format(
                    "Espaço %s sem capacidade para %s: livre %.3f m³, necessário %.3f m³.",
                    id, item.getNome(), getVolumeLivre(), item.getVolume()));
        }
        itens.add(item);
    }

    public Item retirar(String idItem) throws ItemNaoEncontradoException {
        for (Item item : itens) {
            if (item.getId().equals(idItem)) {
                itens.remove(item);
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item " + idItem + " não encontrado no espaço " + id + ".");
    }

    public List<Item> retirarTodos() {
        List<Item> retirados = new ArrayList<>(itens);
        itens.clear();
        return retirados;
    }

    public void exibirResumo() {
        System.out.printf("Espaço %s | capacidade %.2f m³ | livre %.3f m³ | R$ %.2f/mês | %s%n",
                id, capacidade, getVolumeLivre(), precoMensal, alugado ? "ALUGADO" : "DISPONÍVEL");
    }

    public void listarResumo() {
        if (itens.isEmpty()) {
            System.out.println("   (nenhum item guardado)");
            return;
        }
        for (Item item : itens) {
            item.exibirResumo();
        }
    }

    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("Nenhum item guardado no espaço " + id + ".");
            return;
        }
        System.out.println("ITENS NO ESPAÇO " + id + ":");
        for (Item item : itens) {
            item.exibirDetalhes();
            System.out.println("----------------------------");
        }
    }
}
