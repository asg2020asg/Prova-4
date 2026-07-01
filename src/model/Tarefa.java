package model;

public class Tarefa {
    private int id;
    private String titulo;
    private String responsavel;
    private String prioridade;
    private int projetoId;

    public Tarefa(int id, String titulo, String responsavel, String prioridade, int projetoId) {
        this.id = id;
        this.titulo = titulo;
        this.responsavel = responsavel;
        this.prioridade = prioridade;
        this.projetoId = projetoId;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getResponsavel(){
        return responsavel;
    }

    public void setResponsavel(String responsavel){
        this.responsavel = responsavel;
    }

    public String getPrioridade(){
        return prioridade;
    }

    public void setPrioridade(String prioridade){
        this.prioridade = prioridade;
    }

    public int getProjetoId() {
        return projetoId;
    }

    public void setProjetoId(int projetoId) {
        this.projetoId = projetoId;
    }
}
