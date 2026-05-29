package model.repository;

import model.entity.Oficina;

import java.util.Map;
import java.util.HashMap;

public class OficinaRepository {

    private Map<Long, Oficina> oficinas = new HashMap<>();

    public void adicionarOficina(Oficina oficina) {
        oficinas.put(oficina.getId(), oficina);
    }

    public Oficina buscarOficinaPorId(Long id) {
        return oficinas.get(id);
    }

    public Map<Long, Oficina> listarOficinas() {
        return oficinas;
    }

    public void removerOficina(Long id) {
        oficinas.remove(id);
    }
}
