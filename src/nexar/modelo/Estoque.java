package nexar.modelo;

import java.util.ArrayList;
import java.util.List;

import nexar.excecoes.ClienteNaoAutorizadoException;

public class Estoque {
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
