package nexar.modelo;

public class Equipamento extends Item {
    private String precisao;
    private String garantia;
    private String numeroDeSerie;

    public Equipamento(Cliente dono, int quantidade, String id, String nome, String unidade,
                       String marca, double volume, String precisao, String garantia,
                       String numeroDeSerie) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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
