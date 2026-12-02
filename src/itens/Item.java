package itens;

import clientes.Cliente;

public abstract class Item {
    protected double qtd;
    protected String ID;
    protected String nome;
    protected String SI;
    protected String marca;
    protected Cliente cliente;

    public Item(double qtd, String ID, String nome, String SI, String marca, Cliente cliente) {
        this.qtd = qtd;
        this.ID = ID;
        this.nome = nome;
        this.SI = SI;
        this.marca = marca;
        this.cliente = cliente;
    }

    protected void exibirBase() {
        System.out.println("ID: " + ID);
        System.out.println("Nome: " + nome);
        System.out.println("Marca: " + marca);
        System.out.println("Qtd: " + qtd + " " + SI);
    }

    public abstract void exibirDetalhes();

    public double adicionarQTD(int valor) {
        return qtd += valor;
    }

    public void removerQTD(int valor) {
        if (valor <= qtd) {
            qtd -= valor;
            System.out.println("Quantidade adicionada ao Estoque (total: " + qtd + " " + SI + ")");
        } else {
            System.out.println("Quantidade em estoque insuficiente!");
        }
    }
}
