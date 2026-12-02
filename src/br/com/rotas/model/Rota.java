package br.com.rotas.model;

public class Rota {
    private int id;
    private String origem;
    private String destino;
    private double distanciaKm;

    public Rota() {}

    public Rota(int id, String origem, String destino, double distanciaKm) {
        this.id = id;
        this.origem = origem;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public double getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(double distanciaKm) { this.distanciaKm = distanciaKm; }

    @Override
    public String toString() {
        return String.format("Rota[id=%d, %s -> %s, %.2f km]",
                id, origem, destino, distanciaKm);
    }
}
