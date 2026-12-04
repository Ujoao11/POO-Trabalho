package nexar.modelo;

public class Cliente implements Alugar {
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
