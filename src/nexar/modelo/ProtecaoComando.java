package nexar.modelo;

public class ProtecaoComando extends Item {
    private double corrente;
    private String curva;
    private int polos;

    public ProtecaoComando(Cliente dono, int quantidade, String id, String nome, String unidade,
                           String marca, double volume, double corrente, String curva, int polos) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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
