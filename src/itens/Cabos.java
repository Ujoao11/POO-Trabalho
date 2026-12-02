package itens;

import clientes.Cliente;

public class Cabos extends Item {
    private double secao;
    private String tipo;
    private String cor;

    public Cabos(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                 double secao, String tipo, String cor) {
        super(qtd, id, nome, si, marca, cliente);
        this.secao = secao;
        this.tipo = tipo;
        this.cor = cor;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Cabos ---");
        exibirBase();
        System.out.println("Seção: " + secao + " mm²");
        System.out.println("Tipo: " + tipo);
        System.out.println("Cor: " + cor);
    }
}
