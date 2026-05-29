package model.entity;

public class Aluno {

    // contador compartilhado entre TODOS os alunos
    private static Long contadorId = 1L;

    private final Long id;
    private String nome;
    private String cpf;

    public Aluno(String nome, String cpf) {
        this.id = contadorId++;
        this.nome = nome;
        this.cpf = cpf;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}