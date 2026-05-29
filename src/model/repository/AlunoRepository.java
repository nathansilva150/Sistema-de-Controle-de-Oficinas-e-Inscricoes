package model.repository;

import model.entity.Aluno;

import java.util.HashMap;
import java.util.Map;

public class AlunoRepository {

    private Map<Long, Aluno> alunos = new HashMap<>();

    public void adicionarAluno(Aluno aluno) {
        alunos.put(aluno.getId(), aluno);
    }

    public Aluno buscarAlunoPorId(Long id) {
        return alunos.get(id);
    }

    public Map<Long, Aluno> listarAlunos() {
        return alunos;
    }

    public void removerAluno(Long id) {
        alunos.remove(id);
    }
}
