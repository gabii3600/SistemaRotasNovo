package br.com.rotas.model;

import java.time.LocalDate;

public class Viagem {
    private int id;
    private LocalDate data;
    private Motorista motorista;
    private Veiculo veiculo;
    private Rota rota;

    public Viagem() {}

    public Viagem(int id, LocalDate data, Motorista motorista,
                  Veiculo veiculo, Rota rota) {
        this.id = id;
        this.data = data;
        this.motorista = motorista;
        this.veiculo = veiculo;
        this.rota = rota;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public Motorista getMotorista() { return motorista; }
    public void setMotorista(Motorista motorista) { this.motorista = motorista; }
    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }
    public Rota getRota() { return rota; }
    public void setRota(Rota rota) { this.rota = rota; }

    @Override
    public String toString() {
        return String.format(
            "Viagem[id=%d, data=%s]\n  %s\n  %s\n  %s",
            id, data, motorista, veiculo, rota);
    }
}