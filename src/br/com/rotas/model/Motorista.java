package br.com.rotas.model;

public class Motorista {
    private int id;
    private String nome;
    private String cnh;
    private String telefone;

    public Motorista() {}

    public Motorista(int id, String nome, String cnh, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cnh = cnh;
        this.telefone = telefone;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCnh() { return cnh; }
    public void setCnh(String cnh) { this.cnh = cnh; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return String.format("Motorista[id=%d, nome=%s, cnh=%s, tel=%s]",
                id, nome, cnh, telefone);
    }
}
