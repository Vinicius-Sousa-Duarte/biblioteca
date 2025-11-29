package com.umc.biblioteca.controller;

import com.umc.biblioteca.dao.AlunoDAO;
import com.umc.biblioteca.dao.EmprestimoDAO;
import com.umc.biblioteca.dao.LivroDAO;
import com.umc.biblioteca.model.Aluno;
import com.umc.biblioteca.model.Emprestimo;
import com.umc.biblioteca.model.Livro;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BibliotecaController {
    private AlunoDAO alunoDAO = new AlunoDAO();
    private LivroDAO livroDAO = new LivroDAO();
    private EmprestimoDAO emprestimoDAO = new EmprestimoDAO();

    public void cadastrarAluno(String nome, String matricula, String turma) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setTurma(turma);
        alunoDAO.salvar(aluno);
    }

    public void cadastrarLivro(String titulo, String autor, int ano, int qtd) {
        Livro l = new Livro(titulo, autor, ano, qtd);
        livroDAO.salvar(l);
    }

    public String realizarEmprestimo(int idAluno, int idLivro) {
        Livro livro = livroDAO.buscarPorId(idLivro);
        if (livro != null && livro.getQuantidadeDisponivel() > 0) {
            Aluno aluno = new Aluno();
            aluno.setId(idAluno);

            Emprestimo emp = new Emprestimo();
            emp.setAluno(aluno);
            emp.setLivro(livro);
            emp.setDataEmprestimo(LocalDate.now());
            emp.setDataPrevistaDevolucao(LocalDate.now().plusDays(7));

            emprestimoDAO.registrar(emp);
            livroDAO.atualizarQuantidade(idLivro, livro.getQuantidadeDisponivel() - 1);
            return "Empréstimo realizado com sucesso!";
        } else {
            return "Livro indisponível ou não encontrado.";
        }
    }

    public void realizarDevolucao(int idEmprestimo, int idLivro) {
        emprestimoDAO.devolver(idEmprestimo, LocalDate.now());
        Livro livro = livroDAO.buscarPorId(idLivro);
        if (livro != null) {
            livroDAO.atualizarQuantidade(idLivro, livro.getQuantidadeDisponivel() + 1);
        }
    }

    public void imprimirRelatorioAtrasados() {
        List<Emprestimo> atrasados = emprestimoDAO.listarAtrasados();
        System.out.println("--- RELATÓRIO DE EMPRÉSTIMOS ATRASADOS ---");
        for (Emprestimo e : atrasados) {
            long diasAtraso = ChronoUnit.DAYS.between(e.getDataPrevistaDevolucao(), LocalDate.now());
            System.out.println("Aluno: " + e.getAluno().getNome());
            System.out.println("Livro: " + e.getLivro().getTitulo());
            System.out.println("Data Prevista: " + e.getDataPrevistaDevolucao());
            System.out.println("Dias de Atraso: " + diasAtraso);
            System.out.println("---------------------------------");
        }
    }
}