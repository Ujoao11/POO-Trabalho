package nexar.modelo;

public abstract class Item {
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
