package com.umc.biblioteca.dao;

import com.umc.biblioteca.model.Aluno;
import com.umc.biblioteca.model.Emprestimo;
import com.umc.biblioteca.model.Livro;
import com.umc.biblioteca.util.ConexaoDB;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO {

    public void registrar(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimo (aluno_id, livro_id, data_emprestimo, data_prevista_devolucao) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, emprestimo.getAluno().getId());
            stmt.setInt(2, emprestimo.getLivro().getId());
            stmt.setDate(3, Date.valueOf(emprestimo.getDataEmprestimo()));
            stmt.setDate(4, Date.valueOf(emprestimo.getDataPrevistaDevolucao()));
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void devolver(int id, LocalDate dataDevolucao) {
        String sql = "UPDATE emprestimo SET data_devolucao_real = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(dataDevolucao));
            stmt.setInt(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Emprestimo> listarAtrasados() {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT e.*, a.nome, l.titulo " +
                     "FROM emprestimo e " +
                     "JOIN aluno a ON e.aluno_id = a.id " +
                     "JOIN livro l ON e.livro_id = l.id " +
                     "WHERE e.data_prevista_devolucao < CURDATE() AND e.data_devolucao_real IS NULL";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Emprestimo e = new Emprestimo();
                e.setId(rs.getInt("id"));
                e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
                e.setDataPrevistaDevolucao(rs.getDate("data_prevista_devolucao").toLocalDate());

                Aluno a = new Aluno();
                a.setId(rs.getInt("aluno_id"));
                a.setNome(rs.getString("nome"));
                e.setAluno(a);

                Livro l = new Livro();
                l.setId(rs.getInt("livro_id"));
                l.setTitulo(rs.getString("titulo"));
                e.setLivro(l);

                lista.add(e);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}