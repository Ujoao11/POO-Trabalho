package nexar.modelo;

public class Acabamento extends Item {
    private String design;
    private double corrente;

    public Acabamento(Cliente dono, int quantidade, String id, String nome, String unidade,
                      String marca, double volume, String design, double corrente) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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
