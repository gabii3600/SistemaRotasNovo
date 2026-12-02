package br.com.rotas.dao;

import br.com.rotas.factory.Conexao;
import br.com.rotas.model.Rota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RotaDAO {
    
     // --- MÉTODO CADASTRAR ---
    public void cadastrar(Rota r) throws SQLException {
        String sql = "INSERT INTO rota (origem, destino, distancia_km) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, r.getOrigem());
            stmt.setString(2, r.getDestino());
            stmt.setDouble(3, r.getDistanciaKm());
            stmt.executeUpdate();
        }
    }
    public List<Rota> listar() throws SQLException {
        List<Rota> lista = new ArrayList<>();
        String sql = "SELECT * FROM rota";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Rota r = new Rota();
                r.setId(rs.getInt("id"));
                r.setOrigem(rs.getString("origem"));
                r.setDestino(rs.getString("destino"));
                r.setDistanciaKm(rs.getDouble("distancia_km"));
                lista.add(r);
            }
        }
        return lista;
    }

    public void salvar(Rota r) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Rota buscar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}