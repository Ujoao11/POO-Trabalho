package itens;

public class Cabos extends Item {
    private double secao;
    private String tipo;
    private String cor;

    public Cabos(int quantidade, String id, String nome, String unidade, String marca,
                 double precoUnitario, double secao, String tipo, String cor) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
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
