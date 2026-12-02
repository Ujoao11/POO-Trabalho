package itens;

public abstract class Item {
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
