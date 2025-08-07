package org.example.dao;

import org.example.model.Aluguel;
import org.example.model.AluguelDevolucao;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {

    public void cadastrarAluguel(Aluguel aluguel) {
        String query = "INSERT INTO aluguel (cliente_id, filme_id, dataAluguel) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, aluguel.getClienteId());
            stmt.setInt(2, aluguel.getFilmeId());
            stmt.setDate(3, Date.valueOf(aluguel.getAluguel()));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<AluguelDevolucao> listarAlugueisDevolucoes() {
        String query = "SELECT a.id AS id \n" +
                ",f.titulo AS tituloFilme \n" +
                ",c.nome AS nomeCliente \n" +
                ",a.dataAluguel AS dataAluguel\n" +
                "FROM aluguel a \n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c \n" +
                "ON a.cliente_id = c.id \n" +
                "WHERE dataDevolucao IS NULL;";

        List<AluguelDevolucao> devolucoes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String tituloFilme = rs.getNString("tituloFilme");
                String nomeCliente = rs.getNString("nomeCliente");
                LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();

                AluguelDevolucao devolucao = new AluguelDevolucao(id, dataAluguel, tituloFilme, nomeCliente);
                devolucoes.add(devolucao);
            }

        } catch (SQLException e) {
            e.printStackTrace();

        }
        return devolucoes;
    }

    public void registroDeVolucao(int id) {
        String query = "UPDATE aluguel set dataDevolucao = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Aluguel> listarAlugueis() {
        String query = "SELECT a.id AS id \n" +
                ",f.titulo AS tituloFilme \n" +
                ",c.nome AS nomeCliente \n" +
                ",a.dataAluguel AS dataAluguel \n" +
                ",a.dataDevolucao AS dataDevolucao \n" +
                "FROM aluguel a \n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c \n" +
                "ON a.cliente_id = c.id;";

        List<Aluguel> listarTodos = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                int nome = rs.getInt("n");
                int filmeId = rs.getInt("filme_id");
                LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();
                Date dataDevolucao = rs.getDate("dataDevolucao");

                Aluguel todosListados = new Aluguel(id, nome, filmeId, dataAluguel, dataDevolucao);
                listarTodos.add(todosListados);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listarTodos;
    }
}