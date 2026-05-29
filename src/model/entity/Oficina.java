package model.entity;

public class Oficina {
    private static Long contadorId = 1L;

    private final Long id;
    private String titulo;
    private String cargaHoraria;
    private int vagasDisponiveis;

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(String cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public int getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public void setVagasDisponiveis(int vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
    }

    public Oficina(String titulo, String cargaHoraria, int vagasDisponiveis) {
        this.id = contadorId++;
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
        this.vagasDisponiveis = vagasDisponiveis;
    }
}
