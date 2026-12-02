package itens;

import clientes.Cliente;

public class Iluminacao extends Item {
    private double potencia;
    private String corTemperatura;
    private double tensao;

    public Iluminacao(double qtd, String id, String nome, String si, String marca, Cliente cliente,
                      double potencia, String corTemperatura, double tensao) {
        super(qtd, id, nome, si, marca, cliente);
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
