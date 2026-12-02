package itens;

import clientes.Cliente;

public class Passagem extends Item {
    private double diametro;
    private String material;
    private String tipo;

    public Passagem(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                    double diametro, String material, String tipo) {
        super(qtd, id, nome, si, marca, cliente);
        this.diametro = diametro;
        this.material = material;
        this.tipo = tipo;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Passagem ---");
        exibirBase();
        System.out.println("Diâmetro: " + diametro + " mm");
        System.out.println("Material: " + material);
        System.out.println("Tipo: " + tipo);
    }
}
