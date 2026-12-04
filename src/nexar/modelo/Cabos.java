package nexar.modelo;

public class Cabos extends Item {
    private double secao;
    private String tipo;
    private String cor;

    public Cabos(Cliente dono, int quantidade, String id, String nome, String unidade,
                 String marca, double volume, double secao, String tipo, String cor) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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
