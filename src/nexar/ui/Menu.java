package nexar.ui;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import nexar.excecoes.ClienteNaoAutorizadoException;
import nexar.excecoes.EspacoInsuficienteException;
import nexar.excecoes.ItemDuplicadoException;
import nexar.excecoes.ItemNaoEncontradoException;
import nexar.fabrica.ItemFactory;
import nexar.modelo.Aluguel;
import nexar.modelo.Cliente;
import nexar.modelo.Espaco;
import nexar.modelo.Estoque;
import nexar.modelo.Item;

public class Menu {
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
        System.out.println("\n========== NEXAR: ARMAZÉM DE MATERIAIS ELÉTRICOS ==========");
        System.out.println("           O ÚNICO LUGAR QUE SEUS CABOS NÃO DÃO NÓ");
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
