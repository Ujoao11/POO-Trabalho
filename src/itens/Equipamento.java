package itens;

import clientes.Cliente;

public class Equipamento extends Item {
    private String precisao;
    private String garantia;
    private String numeroDeSerie;

    public Equipamento(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                       String precisao, String garantia, String numeroDeSerie) {
        super(qtd, id, nome, si, marca, cliente);
        this.precisao = precisao;
        this.garantia = garantia;
        this.numeroDeSerie = numeroDeSerie;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Equipamento ---");
        exibirBase();
        System.out.println("Precisão: " + precisao);
        System.out.println("Garantia: " + garantia);
        System.out.println("Nº de série: " + numeroDeSerie);
    }
}
