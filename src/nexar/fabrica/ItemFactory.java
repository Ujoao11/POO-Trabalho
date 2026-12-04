package nexar.fabrica;

import nexar.modelo.Acabamento;
import nexar.modelo.Cabos;
import nexar.modelo.Cliente;
import nexar.modelo.Equipamento;
import nexar.modelo.Iluminacao;
import nexar.modelo.Item;
import nexar.modelo.Passagem;
import nexar.modelo.ProtecaoComando;

public class ItemFactory {
    private ItemFactory() {
    }

    public static Item criar(String tipo, Cliente dono, int quantidade, String id, String nome,
                             String unidade, String marca, double volume, String... atributos) {
        switch (tipo.toLowerCase()) {
            case "equipamento":
                return new Equipamento(dono, quantidade, id, nome, unidade, marca, volume,
                        atributos[0], atributos[1], atributos[2]);
            case "iluminacao":
                return new Iluminacao(dono, quantidade, id, nome, unidade, marca, volume,
                        Double.parseDouble(atributos[0]), atributos[1], Double.parseDouble(atributos[2]));
            case "protecaocomando":
                return new ProtecaoComando(dono, quantidade, id, nome, unidade, marca, volume,
                        Double.parseDouble(atributos[0]), atributos[1], Integer.parseInt(atributos[2]));
            case "cabos":
                return new Cabos(dono, quantidade, id, nome, unidade, marca, volume,
                        Double.parseDouble(atributos[0]), atributos[1], atributos[2]);
            case "passagem":
                return new Passagem(dono, quantidade, id, nome, unidade, marca, volume,
                        Double.parseDouble(atributos[0]), atributos[1], atributos[2]);
            case "acabamento":
                return new Acabamento(dono, quantidade, id, nome, unidade, marca, volume,
                        atributos[0], Double.parseDouble(atributos[1]));
            default:
                throw new IllegalArgumentException("Tipo de item desconhecido: " + tipo);
        }
    }
}
