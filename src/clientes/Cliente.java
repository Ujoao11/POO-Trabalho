package clientes;

public class Cliente implements Alugar {
    private String telefone;
    private String email;
    private String nome;
    private String documento;
    private boolean inadimplente;
    private boolean cadastroRegular;
    private double aluguel;

    public Cliente(String telefone, String email, String nome, String documento) {
        this.telefone = telefone;
        this.email = email;
        this.nome = nome;
        this.documento = documento;
    }

    public void exibirContato() {
        System.out.println("Cliente: " + nome);
        System.out.println("O número do Cliente é: " + telefone);
        System.out.println("O e-mail do Cliente é: " + email);
        System.out.println("O documento do Cliente é: " + documento);
    }

    @Override
    public boolean possuiPendenciasFinanceiras() {
        return this.inadimplente;
    }

    @Override
    public boolean temCadastroRegular() {
        return this.cadastroRegular;
    }

    @Override
    public double AdicionarValorAluguel(double valor) {
        return aluguel = valor;
    }
}
