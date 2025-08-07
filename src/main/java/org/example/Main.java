package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.model.Aluguel;
import org.example.model.AluguelDevolucao;
import org.example.model.Cliente;
import org.example.model.Filme;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println(" === LOCADORA DE FILMES ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar filme");
        System.out.println("3 - Realizar aluguel");
        System.out.println("4 - Devolver Filme");
        System.out.println("5 - Listar todos os clientes");
        System.out.println("6 - Listar todos os filmes");
        System.out.println("7 - Listar todos os aluguéis");
        System.out.println("8 - Listar alguéis pendentes");
        System.out.println("9 - Listar filmes por cliente");
        System.out.println("10 - Listar clientes por filme");
        System.out.println("0 - Sair");

        int opcao = SC.nextInt();
        SC.nextLine();


        switch (opcao) {
            case 1: {
                cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;
            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                listarTodosClientes();
                break;
            }
            case 6: {
                listarTodosFilmes();
                break;
            }
            case 7: {
                listarTodosAlugueis();
                break;
            }
            case 8: {
                listarAlugueisPendentes();
                break;
            }
            case 0: {
                sair = true;
                break;
            }
        }
        if (!sair) {
            inicio();
        }
    }

    public static void cadastrarCliente() {

        System.out.println("Digite o nome do cliente: ");
        String nome = SC.nextLine();

        System.out.println("Digite o email do cliente: ");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);

        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliete(cliente);
    }

    public static void cadastrarFilme() {

        System.out.println("Digite o titulo do filme: ");
        String titulo = SC.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = SC.nextLine();

        System.out.println("Digite o ano do lançamento do filme: ");
        int anoLancamento = SC.nextInt();

        Filme filme = new Filme(titulo, genero, anoLancamento);

        FilmeDAO dao = new FilmeDAO();
        dao.cadastraFilme(filme);
    }

    public static void alugarFilme(){

        //LISTA DE CLIENTES
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.listarClientes();

        for(Cliente cliente : clientes){
            System.out.println("Id: " + cliente.getId() + "| Nome: " + cliente.getNome() + "| Email: " + cliente.getEmail());
        }

        System.out.println("Digite o ID do cliente que irá fazer locação: ");
        int idCliente = SC.nextInt();
        SC.nextLine();

        //LISTA DE FILMES
        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        for(Filme filme: filmes){
            System.out.println("Id: " + filme.getId() + "|Titulo: " + filme.getTitulo() + "|Gênero: " + filme.getGenero());
        }

        System.out.println("Digite o ID do filme que será alugado: ");
        int idFilme = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(idFilme, idCliente, data, null);
        AluguelDAO aluguelDAO = new AluguelDAO();
        aluguelDAO.cadastrarAluguel(aluguel);
    }

    public static void  devolverFilme(){

        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("|ID Aluguel: " + devolucao.getId() + "\n|Titulo do Filme: " + devolucao.getTituloFilme() + "\n|Cliente: " + devolucao.getClienteNome() + "\n|Data de Locação: " + devolucao.getAluguel());
            System.out.println("-------------------------------------------------");
        }

        System.out.println("Digite o ID do Aluguel que deseja devolver: ");
        int idAluguel = SC.nextInt();
        SC.nextLine();

        aluguelDAO.registroDeVolucao(idAluguel);
    }

    public static void listarTodosClientes(){

        System.out.println("--------------------------------");
        System.out.println(" === LISTA DE TODOS OS CLIENTES ===");

        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.listarClientes();

        for(Cliente cliente : clientes){
            System.out.println("Id: " + cliente.getId() + "| Nome: " + cliente.getNome() + "| Email: " + cliente.getEmail());
        }
        System.out.println("--------------------------------");

    }
    public static void listarTodosFilmes(){
        System.out.println("--------------------------------");
        System.out.println(" === LISTA DE TODOS OS FILMES ===");

        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        for(Filme filme: filmes){
            System.out.println("|Titulo: " + filme.getTitulo() + "| Gênero: " + filme.getGenero());
        }
        System.out.println("--------------------------------");

    }

    public static void listarTodosAlugueis(){

        AluguelDAO dao = new AluguelDAO();
        List<Aluguel> todosAlugueis = dao.listarAlugueis();

        for(Aluguel alugueisTodos : todosAlugueis){
            System.out.println("|ID Aluguel: " + alugueisTodos.getId() + "\n|ID do cliente: " + alugueisTodos.getClienteId() + "\n|ID de filme: " + alugueisTodos.getFilmeId() + "\n|Data de Locação: " + alugueisTodos.getAluguel() + "\n|Data de Devolução: " + alugueisTodos.getDataDevolucao());        }
            System.out.println("-------------------------------------------------");
    }

    public static void listarAlugueisPendentes(){

        AluguelDAO aluguelDAO = new AluguelDAO();
        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("|ID Aluguel: " + devolucao.getId() + "\n|Titulo do Filme: " + devolucao.getTituloFilme() + "\n|Cliente: " + devolucao.getClienteNome() + "\n|Data de Locação: " + devolucao.getAluguel());
            System.out.println("-------------------------------------------------");
        }
    }
}