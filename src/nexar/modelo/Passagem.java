package nexar.modelo;

public class Passagem extends Item {
    private double diametro;
    private String material;
    private String tipo;

    public Passagem(Cliente dono, int quantidade, String id, String nome, String unidade,
                    String marca, double volume, double diametro, String material, String tipo) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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
