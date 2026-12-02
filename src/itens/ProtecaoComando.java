package itens;

public class ProtecaoComando extends Item {
    private double corrente;
    private String curva;
    private int polos;

    public ProtecaoComando(int quantidade, String id, String nome, String unidade, String marca,
                           double precoUnitario, double corrente, String curva, int polos) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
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
