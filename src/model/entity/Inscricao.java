package model.entity;

public class Inscricao {

    private static Long contadorId = 1L;

    private final Long id;
    private Aluno aluno;
    private Oficina oficina;
    private String status;

    public Inscricao(Aluno aluno, Oficina oficina, String status) {
        this.id = contadorId++;
        this.aluno = aluno;
        this.oficina = oficina;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Oficina getOficina() {
        return oficina;
    }

    public void setOficina(Oficina oficina) {
        this.oficina = oficina;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
