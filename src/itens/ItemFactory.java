package itens;

/**
 * Simple Factory (Static Factory): centraliza a criação dos itens e
 * valida os atributos antes de instanciar a subclasse correta.
 */
public class ItemFactory {
    private ItemFactory() {
    }

    private static int atributosEsperados(String tipo) {
        switch (tipo) {
            case "equipamento":
            case "iluminacao":
            case "protecaocomando":
            case "cabos":
            case "passagem":
                return 3;
            case "acabamento":
                return 2;
            default:
                throw new IllegalArgumentException("Tipo de item desconhecido: " + tipo);
        }
    }

    public static Item criar(String tipo, int quantidade, String id, String nome, String unidade,
                             String marca, double precoUnitario, String... atributos) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do item não pode ser nulo.");
        }
        String chave = tipo.toLowerCase();
        int esperados = atributosEsperados(chave);
        if (atributos == null || atributos.length != esperados) {
            int recebidos = (atributos == null) ? 0 : atributos.length;
            throw new IllegalArgumentException("O tipo '" + tipo + "' exige " + esperados
                    + " atributos específicos, mas recebeu " + recebidos + ".");
        }

        try {
            switch (chave) {
                case "equipamento":
                    return new Equipamento(quantidade, id, nome, unidade, marca, precoUnitario,
                            atributos[0], atributos[1], atributos[2]);
                case "iluminacao":
                    return new Iluminacao(quantidade, id, nome, unidade, marca, precoUnitario,
                            Double.parseDouble(atributos[0]), atributos[1], Double.parseDouble(atributos[2]));
                case "protecaocomando":
                    return new ProtecaoComando(quantidade, id, nome, unidade, marca, precoUnitario,
                            Double.parseDouble(atributos[0]), atributos[1], Integer.parseInt(atributos[2]));
                case "cabos":
                    return new Cabos(quantidade, id, nome, unidade, marca, precoUnitario,
                            Double.parseDouble(atributos[0]), atributos[1], atributos[2]);
                case "passagem":
                    return new Passagem(quantidade, id, nome, unidade, marca, precoUnitario,
                            Double.parseDouble(atributos[0]), atributos[1], atributos[2]);
                default:
                    return new Acabamento(quantidade, id, nome, unidade, marca, precoUnitario,
                            atributos[0], Double.parseDouble(atributos[1]));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Atributo numérico inválido para o tipo '" + tipo
                    + "': " + e.getMessage());
        }
    }
}
