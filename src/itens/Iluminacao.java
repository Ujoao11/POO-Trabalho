package itens;

public class Iluminacao extends Item {
    private double potencia;
    private String corTemperatura;
    private double tensao;

    public Iluminacao(int quantidade, String id, String nome, String unidade, String marca,
                      double precoUnitario, double potencia, String corTemperatura, double tensao) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
        this.potencia = potencia;
        this.corTemperatura = corTemperatura;
        this.tensao = tensao;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Iluminação ---");
        exibirBase();
        System.out.println("Potência: " + potencia + " W");
        System.out.println("Cor/Temperatura: " + corTemperatura);
        System.out.println("Tensão: " + tensao + " V");
    }
}
