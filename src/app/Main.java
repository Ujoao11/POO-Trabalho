package aplicativo;

import clientes.Aluguel;
import clientes.Cliente;
import clientes.ClienteNaoAutorizadoException;
import estoque.Estoque;
import estoque.ItemDuplicadoException;
import estoque.ItemNaoEncontradoException;
import itens.EstoqueInsuficienteException;
import itens.Item;
import itens.ItemFactory;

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
