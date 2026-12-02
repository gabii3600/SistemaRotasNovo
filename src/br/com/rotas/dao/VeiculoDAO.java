package br.com.rotas.dao;

import br.com.rotas.factory.Conexao;
import br.com.rotas.model.Veiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {
    
     // --- MÉTODO CADASTRAR ---
    public void cadastrar(Veiculo v) throws SQLException {
        String sql = "INSERT INTO veiculo (placa, modelo, capacidade) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getPlaca());
            stmt.setString(2, v.getModelo());
            stmt.setInt(3, v.getCapacidade());
            stmt.executeUpdate();
        }
    }
    
        public int contar() throws SQLException {
        String sql = "SELECT COUNT(*) FROM veiculo";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
        
    public List<Veiculo> listar() throws SQLException {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM veiculo";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Veiculo v = new Veiculo();
                v.setId(rs.getInt("id"));
                v.setPlaca(rs.getString("placa"));
                v.setModelo(rs.getString("modelo"));
                v.setCapacidade(rs.getInt("capacidade"));
                lista.add(v);
            }
        }
        return lista;
    }
}

