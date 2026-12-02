package itens;

import clientes.Cliente;

public class ProtecaoComando extends Item {
    private double corrente;
    private String curva;
    private int polos;

    public ProtecaoComando(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                           double corrente, String curva, int polos) {
        super(qtd, id, nome, si, marca, cliente);
        this.corrente = corrente;
        this.curva = curva;
        this.polos = polos;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Proteção e Comando ---");
        exibirBase();
        System.out.println("Corrente: " + corrente + " A");
        System.out.println("Curva: " + curva);
        System.out.println("Polos: " + polos);
    }
}
