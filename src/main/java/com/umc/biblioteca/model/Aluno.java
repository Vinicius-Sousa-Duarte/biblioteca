package com.umc.biblioteca.model;

public class Aluno {
    private int id;
    private String nome;
    private String matricula;
    private String turma;

    public Aluno() {}
    public Aluno(String nome, String matricula, String turma) {
        this.nome = nome;
        this.matricula = matricula;
        this.turma = turma;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getTurma() { return turma; }
    public void setTurma(String turma) { this.turma = turma; }
}