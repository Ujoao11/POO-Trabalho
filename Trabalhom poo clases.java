import java.util.ArrayList;
import java.util.List;

// ===== EstoqueInsuficienteException =====
class EstoqueInsuficienteException extends Exception {
    public EstoqueInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

// ===== ItemNaoEncontradoException =====
class ItemNaoEncontradoException extends Exception {
    public ItemNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

// ===== ItemDuplicadoException =====
class ItemDuplicadoException extends Exception {
    public ItemDuplicadoException(String mensagem) {
        super(mensagem);
    }
}

// ===== ClienteNaoAutorizadoException =====
class ClienteNaoAutorizadoException extends Exception {
    public ClienteNaoAutorizadoException(String mensagem) {
        super(mensagem);
    }
}

// ===== Alugar =====
interface Alugar {
    boolean possuiPendenciasFinanceiras();

    boolean temCadastroRegular();

    default boolean podeAlugar() {
        return !possuiPendenciasFinanceiras() && temCadastroRegular();
    }

    double adicionarValorAluguel(double valor);
}

// ===== Cliente =====
class Cliente implements Alugar {
    private String telefone;
    private String email;
    private String nome;
    private String documento;
    private boolean inadimplente;
    private boolean cadastroRegular;
    private double valorAluguel;

    public Cliente(String telefone, String email, String nome, String documento,
                   boolean inadimplente, boolean cadastroRegular) {
        this.telefone = telefone;
        this.email = email;
        this.nome = nome;
        this.documento = documento;
        this.inadimplente = inadimplente;
        this.cadastroRegular = cadastroRegular;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getNome() {
        return nome;
    }

    public String getDocumento() {
        return documento;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setInadimplente(boolean inadimplente) {
        this.inadimplente = inadimplente;
    }

    public void setCadastroRegular(boolean cadastroRegular) {
        this.cadastroRegular = cadastroRegular;
    }

    public void exibirContato() {
        System.out.println("Cliente: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("E-mail: " + email);
        System.out.println("Documento: " + documento);
    }

    @Override
    public boolean possuiPendenciasFinanceiras() {
        return inadimplente;
    }

    @Override
    public boolean temCadastroRegular() {
        return cadastroRegular;
    }

    @Override
    public double adicionarValorAluguel(double valor) {
        valorAluguel += valor;
        return valorAluguel;
    }
}

// ===== Item =====
abstract class Item {
    private int quantidade;
    private final String id;
    private final String nome;
    private final String unidade;
    private final String marca;
    private final double precoUnitario;

    public Item(int quantidade, String id, String nome, String unidade, String marca,
                double precoUnitario) {
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("O preço unitário não pode ser negativo.");
        }
        this.quantidade = quantidade;
        this.id = id;
        this.nome = nome;
        this.unidade = unidade;
        this.marca = marca;
        this.precoUnitario = precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getUnidade() {
        return unidade;
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    protected void exibirBase() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Marca: " + marca);
        System.out.println("Quantidade: " + quantidade + " " + unidade);
        System.out.printf("Preço do aluguel: R$ %.2f por %s%n", precoUnitario, unidade);
    }

    public abstract void exibirDetalhes();

    public int adicionarQuantidade(int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        quantidade += valor;
        return quantidade;
    }

    public void removerQuantidade(int valor) throws EstoqueInsuficienteException {
        if (valor <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (valor > quantidade) {
            throw new EstoqueInsuficienteException("Estoque insuficiente de " + nome
                    + ": disponível " + quantidade + " " + unidade + ", solicitado " + valor + ".");
        }
        quantidade -= valor;
    }
}

// ===== Equipamento =====
class Equipamento extends Item {
    private String precisao;
    private String garantia;
    private String numeroDeSerie;

    public Equipamento(int quantidade, String id, String nome, String unidade, String marca,
                       double precoUnitario, String precisao, String garantia, String numeroDeSerie) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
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

// ===== Iluminacao =====
class Iluminacao extends Item {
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

// ===== ProtecaoComando =====
class ProtecaoComando extends Item {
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

// ===== Cabos =====
class Cabos extends Item {
    private double secao;
    private String tipo;
    private String cor;

    public Cabos(int quantidade, String id, String nome, String unidade, String marca,
                 double precoUnitario, double secao, String tipo, String cor) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
        this.secao = secao;
        this.tipo = tipo;
        this.cor = cor;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Cabos ---");
        exibirBase();
        System.out.println("Seção: " + secao + " mm²");
        System.out.println("Tipo: " + tipo);
        System.out.println("Cor: " + cor);
    }
}

// ===== Passagem =====
class Passagem extends Item {
    private double diametro;
    private String material;
    private String tipo;

    public Passagem(int quantidade, String id, String nome, String unidade, String marca,
                    double precoUnitario, double diametro, String material, String tipo) {
        super(quantidade, id, nome, unidade, marca, precoUnitario);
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

// ===== Acabamento =====
class Acabamento extends Item {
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

// ===== ItemFactory =====
/**
 * Simple Factory (Static Factory): centraliza a criação dos itens e
 * valida os atributos antes de instanciar a subclasse correta.
 */
class ItemFactory {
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

// ===== Estoque =====
class Estoque {
    private List<Item> listaDeItens;

    public Estoque() {
        this.listaDeItens = new ArrayList<>();
    }

    public void adicionarItem(Item item) throws ItemDuplicadoException {
        for (Item existente : listaDeItens) {
            if (existente.getId().equals(item.getId())) {
                throw new ItemDuplicadoException("Já existe um item com o ID " + item.getId()
                        + " no estoque (" + existente.getNome() + ").");
            }
        }
        listaDeItens.add(item);
        System.out.println("Item adicionado ao estoque: " + item.getNome());
    }

    public void removerItem(Item item) {
        if (listaDeItens.remove(item)) {
            System.out.println("Item removido do estoque: " + item.getNome());
        } else {
            System.out.println("Item não encontrado no estoque!");
        }
    }

    public Item buscarPorId(String id) throws ItemNaoEncontradoException {
        for (Item item : listaDeItens) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item " + id + " não encontrado no estoque.");
    }

    public void listarItens() {
        if (listaDeItens.isEmpty()) {
            System.out.println("O estoque está vazio.");
            return;
        }
        System.out.println("ITENS EM ESTOQUE:");
        for (Item item : listaDeItens) {
            item.exibirDetalhes();
            System.out.println("----------------------------");
        }
    }
}

// ===== Aluguel =====
class Aluguel {

    public enum Status {
        ABERTO, FINALIZADO
    }

    // Composição: LinhaAluguel só existe dentro de um Aluguel
    private static class LinhaAluguel {
        private final Item item;
        private final int quantidade;

        private LinhaAluguel(Item item, int quantidade) {
            this.item = item;
            this.quantidade = quantidade;
        }
    }

    private final Cliente cliente;
    private final List<LinhaAluguel> linhas;
    private Status status;
    private double total;

    public Aluguel(Cliente cliente) {
        this.cliente = cliente;
        this.linhas = new ArrayList<>();
        this.status = Status.ABERTO;
        this.total = 0;
    }

    public Status getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }

    public void alugarItem(Estoque estoque, String idItem, int quantidade)
            throws ClienteNaoAutorizadoException, EstoqueInsuficienteException, ItemNaoEncontradoException {
        if (status == Status.FINALIZADO) {
            throw new IllegalStateException("Este aluguel já foi finalizado e não aceita novos itens.");
        }
        if (!cliente.podeAlugar()) {
            throw new ClienteNaoAutorizadoException("Cliente " + cliente.getNome()
                    + " não pode alugar: possui pendências ou cadastro irregular.");
        }

        Item item = estoque.buscarPorId(idItem);
        item.removerQuantidade(quantidade);

        double subtotal = item.getPrecoUnitario() * quantidade;
        linhas.add(new LinhaAluguel(item, quantidade));
        total += subtotal;
        cliente.adicionarValorAluguel(subtotal);

        System.out.printf("%s alugou %d %s de %s (R$ %.2f)%n", cliente.getNome(), quantidade,
                item.getUnidade(), item.getNome(), subtotal);
    }

    public void devolverTudo() {
        if (status == Status.FINALIZADO) {
            System.out.println("Este aluguel já foi finalizado.");
            return;
        }
        for (LinhaAluguel linha : linhas) {
            linha.item.adicionarQuantidade(linha.quantidade);
            System.out.println("Devolvido: " + linha.quantidade + " " + linha.item.getUnidade()
                    + " de " + linha.item.getNome());
        }
        linhas.clear();
        status = Status.FINALIZADO;
    }
}

// ===== Main =====
public class Main {

    private static void cadastrar(Estoque estoque, Item item) {
        try {
            estoque.adicionarItem(item);
        } catch (ItemDuplicadoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        // ItemFactory: (tipo, quantidade, id, nome, unidade, marca, preço, atributos específicos...)
        Item cabo = ItemFactory.criar("cabos", 100, "C01", "Cabo Flexível", "m", "Prysmian", 2.50,
                "2.5", "Flexível", "Azul");
        Item lampada = ItemFactory.criar("iluminacao", 20, "L01", "Lâmpada LED", "un", "Philips", 12.00,
                "9", "6500K", "127");
        Item disjuntor = ItemFactory.criar("protecaocomando", 10, "P01", "Disjuntor", "un", "Siemens", 18.00,
                "20", "C", "1");
        Item multimetro = ItemFactory.criar("equipamento", 3, "E01", "Multímetro", "un", "Fluke", 40.00,
                "0,5%", "12 meses", "SN12345");
        Item conduite = ItemFactory.criar("passagem", 50, "T01", "Eletroduto", "m", "Tigre", 4.00,
                "25", "PVC", "Flexível");
        Item tomada = ItemFactory.criar("acabamento", 30, "A01", "Tomada 2P+T", "un", "Pial", 8.00,
                "Branca", "10");

        cadastrar(estoque, cabo);
        cadastrar(estoque, lampada);
        cadastrar(estoque, disjuntor);
        cadastrar(estoque, multimetro);
        cadastrar(estoque, conduite);
        cadastrar(estoque, tomada);

        System.out.println("\n=== ID duplicado no estoque ===");
        cadastrar(estoque, ItemFactory.criar("cabos", 10, "C01", "Cabo Rígido", "m", "Sil", 3.00,
                "4", "Rígido", "Preto"));

        System.out.println("\n=== Factory com atributos faltando ===");
        try {
            ItemFactory.criar("cabos", 10, "C02", "Cabo Rígido", "m", "Sil", 3.00, "4");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println();
        estoque.listarItens();

        Cliente regular = new Cliente("62999990000", "joao@email.com", "João", "111.111.111-11", false, true);
        Cliente inadimplente = new Cliente("62988880000", "maria@email.com", "Maria", "222.222.222-22", true, true);

        System.out.println("\n=== Aluguel com cliente regular ===");
        Aluguel aluguel1 = new Aluguel(regular);
        try {
            aluguel1.alugarItem(estoque, "E01", 2);
            aluguel1.alugarItem(estoque, "C01", 30);
            System.out.printf("Total do aluguel: R$ %.2f%n", aluguel1.getTotal());
        } catch (ClienteNaoAutorizadoException | EstoqueInsuficienteException | ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Estoque insuficiente ===");
        try {
            aluguel1.alugarItem(estoque, "E01", 5);
        } catch (ClienteNaoAutorizadoException | EstoqueInsuficienteException | ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Item inexistente no estoque ===");
        try {
            aluguel1.alugarItem(estoque, "X99", 1);
        } catch (ClienteNaoAutorizadoException | EstoqueInsuficienteException | ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Cliente inadimplente ===");
        Aluguel aluguel2 = new Aluguel(inadimplente);
        try {
            aluguel2.alugarItem(estoque, "L01", 5);
        } catch (ClienteNaoAutorizadoException | EstoqueInsuficienteException | ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Estoque após aluguéis ===");
        estoque.listarItens();

        System.out.println("\n=== Devolução ===");
        aluguel1.devolverTudo();
        System.out.println("Status do aluguel: " + aluguel1.getStatus());

        System.out.println("\n=== Alugar em aluguel já finalizado ===");
        try {
            aluguel1.alugarItem(estoque, "L01", 1);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (ClienteNaoAutorizadoException | EstoqueInsuficienteException | ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Estoque final ===");
        estoque.listarItens();
    }
}
