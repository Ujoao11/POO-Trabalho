import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

class ClienteNaoAutorizadoException extends Exception {
    public ClienteNaoAutorizadoException(String mensagem) {
        super(mensagem);
    }
}

class EspacoInsuficienteException extends Exception {
    public EspacoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

class ItemNaoEncontradoException extends Exception {
    public ItemNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}

class ItemDuplicadoException extends Exception {
    public ItemDuplicadoException(String mensagem) {
        super(mensagem);
    }
}

interface Alugar {
    boolean possuiPendenciasFinanceiras();

    boolean temCadastroRegular();

    default boolean podeAlugar() {
        return !possuiPendenciasFinanceiras() && temCadastroRegular();
    }

    double adicionarValorAluguel(double valor);
}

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

abstract class Item {
    protected Cliente dono;
    protected int quantidade;
    protected String id;
    protected String nome;
    protected String unidade;
    protected String marca;
    protected double volume;

    public Item(Cliente dono, int quantidade, String id, String nome, String unidade,
                String marca, double volume) {
        this.dono = dono;
        this.quantidade = quantidade;
        this.id = id;
        this.nome = nome;
        this.unidade = unidade;
        this.marca = marca;
        this.volume = volume;
    }

    public Cliente getDono() {
        return dono;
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

    public double getVolume() {
        return volume;
    }

    protected void exibirBase() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Marca: " + marca);
        System.out.println("Dono: " + dono.getNome());
        System.out.println("Quantidade: " + quantidade + " " + unidade);
        System.out.printf("Volume: %.3f m³%n", volume);
    }

    public void exibirResumo() {
        System.out.printf("   - %s | %s | %d %s | %.3f m³%n", id, nome, quantidade, unidade, volume);
    }

    public abstract void exibirDetalhes();
}

class Equipamento extends Item {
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

class Iluminacao extends Item {
    private double potencia;
    private String corTemperatura;
    private double tensao;

    public Iluminacao(Cliente dono, int quantidade, String id, String nome, String unidade,
                      String marca, double volume, double potencia, String corTemperatura,
                      double tensao) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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

class ProtecaoComando extends Item {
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

class Cabos extends Item {
    private double secao;
    private String tipo;
    private String cor;

    public Cabos(Cliente dono, int quantidade, String id, String nome, String unidade,
                 String marca, double volume, double secao, String tipo, String cor) {
        super(dono, quantidade, id, nome, unidade, marca, volume);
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

class Passagem extends Item {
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

class Acabamento extends Item {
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

class ItemFactory {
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

class Espaco {
    private String id;
    private double capacidade;
    private double precoMensal;
    private boolean alugado;
    private List<Item> itens;

    public Espaco(String id, double capacidade, double precoMensal) {
        this.id = id;
        this.capacidade = capacidade;
        this.precoMensal = precoMensal;
        this.alugado = false;
        this.itens = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public double getPrecoMensal() {
        return precoMensal;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public double getVolumeLivre() {
        double ocupado = 0;
        for (Item item : itens) {
            ocupado += item.getVolume();
        }
        return capacidade - ocupado;
    }

    public void guardar(Item item) throws EspacoInsuficienteException, ItemDuplicadoException {
        for (Item existente : itens) {
            if (existente.getId().equals(item.getId())) {
                throw new ItemDuplicadoException("Já existe um item com o ID " + item.getId()
                        + " no espaço " + id + ".");
            }
        }
        if (item.getVolume() > getVolumeLivre()) {
            throw new EspacoInsuficienteException(String.format(
                    "Espaço %s sem capacidade para %s: livre %.3f m³, necessário %.3f m³.",
                    id, item.getNome(), getVolumeLivre(), item.getVolume()));
        }
        itens.add(item);
    }

    public Item retirar(String idItem) throws ItemNaoEncontradoException {
        for (Item item : itens) {
            if (item.getId().equals(idItem)) {
                itens.remove(item);
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item " + idItem + " não encontrado no espaço " + id + ".");
    }

    public List<Item> retirarTodos() {
        List<Item> retirados = new ArrayList<>(itens);
        itens.clear();
        return retirados;
    }

    public void exibirResumo() {
        System.out.printf("Espaço %s | capacidade %.2f m³ | livre %.3f m³ | R$ %.2f/mês | %s%n",
                id, capacidade, getVolumeLivre(), precoMensal, alugado ? "ALUGADO" : "DISPONÍVEL");
    }

    public void listarResumo() {
        if (itens.isEmpty()) {
            System.out.println("   (nenhum item guardado)");
            return;
        }
        for (Item item : itens) {
            item.exibirResumo();
        }
    }

    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("Nenhum item guardado no espaço " + id + ".");
            return;
        }
        System.out.println("ITENS NO ESPAÇO " + id + ":");
        for (Item item : itens) {
            item.exibirDetalhes();
            System.out.println("----------------------------");
        }
    }
}

class Aluguel {

    public enum Status {
        ABERTO, FINALIZADO
    }

    private Cliente cliente;
    private Espaco espaco;
    private int meses;
    private double valor;
    private Status status;

    public Aluguel(Cliente cliente, Espaco espaco, int meses) throws ClienteNaoAutorizadoException {
        if (!cliente.podeAlugar()) {
            throw new ClienteNaoAutorizadoException("Cliente " + cliente.getNome()
                    + " não pode alugar: possui pendências ou cadastro irregular.");
        }
        if (espaco.isAlugado()) {
            throw new IllegalStateException("O espaço " + espaco.getId() + " já está alugado.");
        }
        this.cliente = cliente;
        this.espaco = espaco;
        this.meses = meses;
        this.valor = espaco.getPrecoMensal() * meses;
        this.status = Status.ABERTO;

        espaco.setAlugado(true);
        cliente.adicionarValorAluguel(valor);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Espaco getEspaco() {
        return espaco;
    }

    public int getMeses() {
        return meses;
    }

    public double getValor() {
        return valor;
    }

    public Status getStatus() {
        return status;
    }

    public void guardarItem(Item item) throws EspacoInsuficienteException, ItemDuplicadoException {
        espaco.guardar(item);
        System.out.println(cliente.getNome() + " guardou " + item.getQuantidade() + " "
                + item.getUnidade() + " de " + item.getNome() + " no espaço " + espaco.getId());
    }

    public void retirarItem(String idItem) throws ItemNaoEncontradoException {
        Item item = espaco.retirar(idItem);
        System.out.println(cliente.getNome() + " retirou " + item.getNome() + " do espaço " + espaco.getId());
    }

    public void encerrar() {
        for (Item item : espaco.retirarTodos()) {
            System.out.println("Devolvido a " + cliente.getNome() + ": " + item.getQuantidade()
                    + " " + item.getUnidade() + " de " + item.getNome());
        }
        espaco.setAlugado(false);
        status = Status.FINALIZADO;
    }

    public void exibirResumo() {
        System.out.printf("Aluguel do espaço %s | %d mês(es) | R$ %.2f | %s%n",
                espaco.getId(), meses, valor, status);
    }
}

class Estoque {
    private List<Espaco> espacos;
    private List<Cliente> clientes;
    private List<Aluguel> alugueis;

    public Estoque() {
        this.espacos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.alugueis = new ArrayList<>();
    }

    public void criarEspaco(String id, double capacidade, double precoMensal) {
        if (buscarEspaco(id) != null) {
            throw new IllegalArgumentException("Já existe um espaço com o ID " + id + ".");
        }
        espacos.add(new Espaco(id, capacidade, precoMensal));
    }

    public Espaco buscarEspaco(String id) {
        for (Espaco espaco : espacos) {
            if (espaco.getId().equalsIgnoreCase(id)) {
                return espaco;
            }
        }
        return null;
    }

    public void cadastrarCliente(Cliente cliente) {
        if (buscarCliente(cliente.getDocumento()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com o documento "
                    + cliente.getDocumento() + ".");
        }
        clientes.add(cliente);
    }

    public Cliente buscarCliente(String documento) {
        for (Cliente cliente : clientes) {
            if (cliente.getDocumento().equals(documento)) {
                return cliente;
            }
        }
        return null;
    }

    public Aluguel alugarEspaco(Cliente cliente, String idEspaco, int meses)
            throws ClienteNaoAutorizadoException {
        Espaco espaco = buscarEspaco(idEspaco);
        if (espaco == null) {
            throw new IllegalArgumentException("O espaço " + idEspaco + " não existe no armazém.");
        }
        Aluguel aluguel = new Aluguel(cliente, espaco, meses);
        alugueis.add(aluguel);
        return aluguel;
    }

    public Aluguel buscarAluguelAberto(String idEspaco) {
        for (Aluguel aluguel : alugueis) {
            if (aluguel.getStatus() == Aluguel.Status.ABERTO
                    && aluguel.getEspaco().getId().equalsIgnoreCase(idEspaco)) {
                return aluguel;
            }
        }
        return null;
    }

    public List<Aluguel> alugueisDoCliente(Cliente cliente) {
        List<Aluguel> resultado = new ArrayList<>();
        for (Aluguel aluguel : alugueis) {
            if (aluguel.getCliente() == cliente) {
                resultado.add(aluguel);
            }
        }
        return resultado;
    }

    public void listarEspacos() {
        if (espacos.isEmpty()) {
            System.out.println("O armazém não possui espaços cadastrados.");
            return;
        }
        System.out.println("ESPAÇOS DO ARMAZÉM:");
        for (Espaco espaco : espacos) {
            espaco.exibirResumo();
        }
    }
}

class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final Estoque armazem;

    public Menu(Estoque armazem) {
        this.armazem = armazem;
    }

    public void iniciar() {
        int opcao = -1;
        try {
            do {
                exibirOpcoes();
                opcao = lerInt("Escolha uma opção: ");
                System.out.println();
                executar(opcao);
            } while (opcao != 0);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Saindo...");
        }
    }

    private void exibirOpcoes() {
        System.out.println("\n========== ARMAZÉM DE MATERIAIS ELÉTRICOS ==========");
        System.out.println("1  - Cadastrar cliente");
        System.out.println("2  - Ver situação de um cliente");
        System.out.println("3  - Listar espaços do armazém");
        System.out.println("4  - Cadastrar novo espaço");
        System.out.println("5  - Alugar espaço");
        System.out.println("6  - Guardar item em espaço alugado");
        System.out.println("7  - Retirar item de um espaço");
        System.out.println("8  - Listar itens de um espaço");
        System.out.println("9  - Encerrar aluguel");
        System.out.println("0  - Sair");
        System.out.println("====================================================");
    }

    private void executar(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarCliente();
                break;
            case 2:
                verSituacaoCliente();
                break;
            case 3:
                armazem.listarEspacos();
                break;
            case 4:
                cadastrarEspaco();
                break;
            case 5:
                alugarEspaco();
                break;
            case 6:
                guardarItem();
                break;
            case 7:
                retirarItem();
                break;
            case 8:
                listarItensDoEspaco();
                break;
            case 9:
                encerrarAluguel();
                break;
            case 0:
                System.out.println("Encerrando o sistema. Até mais!");
                break;
            default:
                System.out.println("Opção inválida. Digite um número do menu.");
        }
    }

    private void cadastrarCliente() {
        System.out.println("--- Cadastrar cliente ---");
        String nome = lerNome();
        String documento = lerDocumento();
        String telefone = lerTelefone();
        String email = lerEmail();
        boolean inadimplente = lerSimNao("Possui pendências financeiras? (s/n): ");
        boolean regular = lerSimNao("Cadastro regular? (s/n): ");
        try {
            armazem.cadastrarCliente(new Cliente(telefone, email, nome, documento, inadimplente, regular));
            System.out.println("Cliente cadastrado: " + nome);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void verSituacaoCliente() {
        System.out.println("--- Situação do cliente ---");
        Cliente cliente = pedirCliente();
        if (cliente == null) {
            return;
        }
        System.out.println();
        cliente.exibirContato();
        System.out.println("Situação: " + (cliente.podeAlugar()
                ? "REGULAR" : "BLOQUEADO (pendências ou cadastro irregular)"));
        System.out.printf("Total já cobrado em aluguéis: R$ %.2f%n", cliente.getValorAluguel());

        List<Aluguel> alugueis = armazem.alugueisDoCliente(cliente);
        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel registrado.");
            return;
        }
        System.out.println("Aluguéis:");
        for (Aluguel aluguel : alugueis) {
            aluguel.exibirResumo();
            if (aluguel.getStatus() == Aluguel.Status.ABERTO) {
                aluguel.getEspaco().listarResumo();
            }
        }
    }

    private void cadastrarEspaco() {
        System.out.println("--- Cadastrar espaço ---");
        String id = lerId("ID do espaço (ex: S04): ");
        double capacidade = lerDoublePositivo("Capacidade (m³): ");
        double preco = lerDoublePositivo("Preço mensal (R$): ");
        try {
            armazem.criarEspaco(id, capacidade, preco);
            System.out.println("Espaço cadastrado: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void alugarEspaco() {
        System.out.println("--- Alugar espaço ---");
        Cliente cliente = pedirCliente();
        if (cliente == null) {
            return;
        }
        armazem.listarEspacos();
        String idEspaco = lerId("ID do espaço: ");
        int meses = lerInt("Quantidade de meses (1 a 120): ", 1, 120);
        try {
            Aluguel aluguel = armazem.alugarEspaco(cliente, idEspaco, meses);
            System.out.printf("%s alugou o espaço %s por %d mês(es): R$ %.2f%n", cliente.getNome(),
                    aluguel.getEspaco().getId(), meses, aluguel.getValor());
        } catch (ClienteNaoAutorizadoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void guardarItem() {
        System.out.println("--- Guardar item ---");
        Aluguel aluguel = pedirAluguelAberto();
        if (aluguel == null) {
            return;
        }
        System.out.println("Tipo do item:");
        System.out.println("1 - Equipamento");
        System.out.println("2 - Iluminação");
        System.out.println("3 - Proteção e Comando");
        System.out.println("4 - Cabos");
        System.out.println("5 - Passagem");
        System.out.println("6 - Acabamento");
        int tipoOpcao = lerInt("Escolha o tipo (1 a 6): ", 1, 6);

        String id = lerId("ID do item: ");
        String nome = lerObrigatorio("Nome: ");
        String marca = lerObrigatorio("Marca: ");
        String unidade = lerUnidade();
        int quantidade = lerInt("Quantidade: ", 1, 100000);
        double volume = lerDoublePositivo("Volume total do lote (m³): ");

        String tipo;
        String[] atributos;
        switch (tipoOpcao) {
            case 1:
                tipo = "equipamento";
                atributos = new String[]{lerObrigatorio("Precisão: "),
                        lerObrigatorio("Garantia: "),
                        lerObrigatorio("Nº de série: ")};
                break;
            case 2:
                tipo = "iluminacao";
                atributos = new String[]{String.valueOf(lerDoublePositivo("Potência (W): ")),
                        lerObrigatorio("Cor/Temperatura: "),
                        String.valueOf(lerDoublePositivo("Tensão (V): "))};
                break;
            case 3:
                tipo = "protecaocomando";
                atributos = new String[]{String.valueOf(lerDoublePositivo("Corrente (A): ")),
                        lerObrigatorio("Curva (ex: B, C, D): "),
                        String.valueOf(lerInt("Polos (1 a 4): ", 1, 4))};
                break;
            case 4:
                tipo = "cabos";
                atributos = new String[]{String.valueOf(lerDoublePositivo("Seção (mm²): ")),
                        lerObrigatorio("Tipo: "), lerObrigatorio("Cor: ")};
                break;
            case 5:
                tipo = "passagem";
                atributos = new String[]{String.valueOf(lerDoublePositivo("Diâmetro (mm): ")),
                        lerObrigatorio("Material: "), lerObrigatorio("Tipo: ")};
                break;
            case 6:
                tipo = "acabamento";
                atributos = new String[]{lerObrigatorio("Design: "),
                        String.valueOf(lerDoublePositivo("Corrente (A): "))};
                break;
            default:
                System.out.println("Tipo inválido.");
                return;
        }

        try {
            Item item = ItemFactory.criar(tipo, aluguel.getCliente(), quantidade, id, nome,
                    unidade, marca, volume, atributos);
            aluguel.guardarItem(item);
        } catch (EspacoInsuficienteException | ItemDuplicadoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar o item: " + e.getMessage());
        }
    }

    private void retirarItem() {
        System.out.println("--- Retirar item ---");
        Aluguel aluguel = pedirAluguelAberto();
        if (aluguel == null) {
            return;
        }
        aluguel.getEspaco().listarResumo();
        String idItem = lerId("ID do item a retirar: ");
        try {
            aluguel.retirarItem(idItem);
        } catch (ItemNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarItensDoEspaco() {
        System.out.println("--- Itens de um espaço ---");
        String idEspaco = lerId("ID do espaço: ");
        Espaco espaco = armazem.buscarEspaco(idEspaco);
        if (espaco == null) {
            System.out.println("Espaço não encontrado.");
            return;
        }
        espaco.listarItens();
    }

    private void encerrarAluguel() {
        System.out.println("--- Encerrar aluguel ---");
        Aluguel aluguel = pedirAluguelAberto();
        if (aluguel == null) {
            return;
        }
        aluguel.encerrar();
        System.out.println("Aluguel encerrado. Status: " + aluguel.getStatus());
    }

    private Cliente pedirCliente() {
        String documento = lerDocumento();
        Cliente cliente = armazem.buscarCliente(documento);
        if (cliente == null) {
            System.out.println("Cliente não encontrado. Cadastre-o na opção 1.");
        }
        return cliente;
    }

    private Aluguel pedirAluguelAberto() {
        String idEspaco = lerId("ID do espaço alugado: ");
        Aluguel aluguel = armazem.buscarAluguelAberto(idEspaco);
        if (aluguel == null) {
            System.out.println("Não há aluguel aberto para o espaço " + idEspaco + ".");
        }
        return aluguel;
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private void mostrarErro(String motivo) {
        System.out.println("Erro: " + motivo + ". Por favor, escreva certo.");
    }

    private boolean soTemNumeros(String texto) {
        if (texto.isEmpty()) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private String lerNome() {
        while (true) {
            String nome = lerTexto("Nome: ");
            boolean ok = nome.length() >= 2;
            for (int i = 0; i < nome.length(); i++) {
                char c = nome.charAt(i);
                if (!Character.isLetter(c) && c != ' ') {
                    ok = false;
                }
            }
            if (ok) {
                return nome;
            }
            mostrarErro("nome inválido, use só letras e espaços (mínimo 2 letras)");
        }
    }

    private String lerEmail() {
        while (true) {
            String email = lerTexto("E-mail: ");
            int arroba = email.indexOf('@');
            int ponto = email.lastIndexOf('.');
            boolean ok = arroba > 0
                    && arroba == email.lastIndexOf('@')
                    && ponto > arroba + 1
                    && ponto < email.length() - 1
                    && !email.contains(" ");
            if (ok) {
                return email;
            }
            mostrarErro("e-mail inválido (exemplo: nome@dominio.com)");
        }
    }

    private String lerTelefone() {
        while (true) {
            String telefone = lerTexto("Telefone (só números, com DDD): ");
            if (!soTemNumeros(telefone)) {
                mostrarErro("o telefone deve ter apenas números");
            } else if (telefone.length() != 10 && telefone.length() != 11) {
                mostrarErro("telefone com quantidade de números errada (10 ou 11 dígitos)");
            } else {
                return telefone;
            }
        }
    }

    private String lerDocumento() {
        while (true) {
            String documento = lerTexto("Documento (CPF/CNPJ, só números): ");
            if (!soTemNumeros(documento)) {
                mostrarErro("o documento deve ter apenas números");
            } else if (documento.length() != 11 && documento.length() != 14) {
                mostrarErro("quantidade de números errada: CPF tem 11 e CNPJ tem 14");
            } else {
                return documento;
            }
        }
    }

    private String lerId(String mensagem) {
        while (true) {
            String id = lerTexto(mensagem);
            if (!id.isEmpty() && !id.contains(" ")) {
                return id;
            }
            mostrarErro("o ID não pode ficar vazio nem ter espaços");
        }
    }

    private String lerObrigatorio(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            if (!texto.isEmpty()) {
                return texto;
            }
            mostrarErro("este campo não pode ficar vazio");
        }
    }

    private String lerUnidade() {
        while (true) {
            String unidade = lerTexto("Unidade (un, m, cx...): ");
            boolean ok = !unidade.isEmpty() && unidade.length() <= 10;
            for (int i = 0; i < unidade.length(); i++) {
                if (!Character.isLetter(unidade.charAt(i))) {
                    ok = false;
                }
            }
            if (ok) {
                return unidade;
            }
            mostrarErro("unidade inválida, use só letras (ex: un, m, cx)");
        }
    }

    private int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                mostrarErro("digite um número inteiro");
            }
        }
    }

    private int lerInt(String mensagem, int min, int max) {
        while (true) {
            int valor = lerInt(mensagem);
            if (valor >= min && valor <= max) {
                return valor;
            }
            mostrarErro("o valor deve estar entre " + min + " e " + max);
        }
    }

    private double lerDoublePositivo(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
                if (valor > 0) {
                    return valor;
                }
                mostrarErro("o valor deve ser maior que zero");
            } catch (NumberFormatException e) {
                mostrarErro("digite um número (ex: 2.5)");
            }
        }
    }

    private boolean lerSimNao(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem).toLowerCase();
            if (resposta.equals("s") || resposta.equals("sim")) {
                return true;
            }
            if (resposta.equals("n") || resposta.equals("nao") || resposta.equals("não")) {
                return false;
            }
            System.out.println("Erro: responda com s ou n. Por favor, escreva certo.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Estoque armazem = new Estoque();

        armazem.criarEspaco("S01", 2.0, 150.0);
        armazem.criarEspaco("S02", 1.0, 90.0);
        armazem.criarEspaco("S03", 0.3, 40.0);

        new Menu(armazem).iniciar();
    }
}
