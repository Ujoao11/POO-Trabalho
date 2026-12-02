package itens;

import clientes.Cliente;

public class Acabamento extends Item {
    private String design;
    private double corrente;

    public Acabamento(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                      String design, double corrente) {
        super(qtd, id, nome, si, marca, cliente);
        this.design = design;
        this.corrente = corrente;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Acabamento ---");
        exibirBase();
        System.out.println("Design: " + design);
        System.out.println("Corrente: " + corrente + " A");
    }
}
