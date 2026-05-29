package model.repository;

import model.entity.Inscricao;

import java.util.HashMap;
import java.util.Map;

public class InscricaoRepository {

    private Map<Long, Inscricao> inscricoes = new HashMap<>();

    public void adicionarInscricao(Inscricao inscricao) {
        inscricoes.put(inscricao.getId(), inscricao);
    }

    public Inscricao buscarInscricaoPorId(Long id) {
        return inscricoes.get(id);
    }

    public Map<Long, Inscricao> listarInscricoes() {
        return inscricoes;
    }

    public void removerInscricao(Long id) {
        inscricoes.remove(id);
    }
}
