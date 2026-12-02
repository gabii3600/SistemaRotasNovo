package br.com.rotas;

import br.com.rotas.dao.RotaDAO;
import br.com.rotas.model.*;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorRotas {

    private final List<Motorista> motoristas = new ArrayList<>();
    private final List<Veiculo>   veiculos   = new ArrayList<>();
    private final List<Viagem>    viagens    = new ArrayList<>();
    private final RotaDAO         rotaDAO    = new RotaDAO();

    private int contadorMotorista = 1;
    private int contadorVeiculo   = 1;
    private int contadorViagem    = 1;

    public void cadastrarMotorista(Motorista m) {
        m.setId(contadorMotorista++);
        motoristas.add(m);
    }

    public void cadastrarVeiculo(Veiculo v) {
        v.setId(contadorVeiculo++);
        veiculos.add(v);
    }

    public void cadastrarRota(Rota r) {
        rotaDAO.salvar(r);
    }

    public void registrarViagem(Viagem v) {
        v.setId(contadorViagem++);
        viagens.add(v);
    }

    public Motorista buscarMotorista(int id) {
        for (Motorista m : motoristas) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Veiculo buscarVeiculo(int id) {
        for (Veiculo v : veiculos) {
            if (v.getId() == id) return v;
        }
        return null;
    }

    public Rota buscarRota(int id) {
        return rotaDAO.buscar(id);
    }

    public void listarMotoristas() {
        System.out.println("\n=== MOTORISTAS ===");
        for (Motorista m : motoristas) System.out.println(m);
    }

    public void listarVeiculos() {
        System.out.println("\n=== VEÍCULOS ===");
        for (Veiculo v : veiculos) System.out.println(v);
    }

    public void listarRotas() throws SQLException {
        System.out.println("\n=== ROTAS ===");
        for (Rota r : rotaDAO.listar()) System.out.println(r);
    }

    public void listarViagens() {
        System.out.println("\n=== VIAGENS ===");
        if (viagens.isEmpty()) {
            System.out.println("Nenhuma viagem registrada.");
            return;
        }
        for (Viagem v : viagens) {
            System.out.println(v);
            System.out.println("-----------------------------------");
        }
    }
}