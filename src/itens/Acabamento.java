package itens;

public class Acabamento extends Item {
    private String design;
    private double corrente;

    public Acabamento(int quantidade, String id, String nome, String unidade, String marca,
                      double precoUnitario, String design, double corrente) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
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
