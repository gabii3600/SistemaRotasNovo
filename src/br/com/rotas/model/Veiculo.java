package br.com.rotas.model;

public class Veiculo {
    private int id;
    private String placa;
    private String modelo;
    private int capacidade;

    public Veiculo() {}

    public Veiculo(int id, String placa, String modelo, int capacidade) {
        this.id = id;
        this.placa = placa;
        this.modelo = modelo;
        this.capacidade = capacidade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    @Override
    public String toString() {
        return String.format("Veiculo[id=%d, placa=%s, modelo=%s, capacidade=%d]",
                id, placa, modelo, capacidade);
    }
}