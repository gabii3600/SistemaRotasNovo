package br.com.rotas.dao;

import br.com.rotas.factory.Conexao;
import br.com.rotas.model.Motorista;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDAO {

    public void cadastrar(Motorista m) throws SQLException {
        String sql = "INSERT INTO motorista (nome, cnh, telefone) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getCnh());
            stmt.setString(3, m.getTelefone());
            stmt.executeUpdate();
            
            // Pega o ID gerado pelo banco e coloca no objeto
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    m.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Motorista> listar() throws SQLException {
        List<Motorista> lista = new ArrayList<>();
        String sql = "SELECT * FROM motorista ORDER BY nome";
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Motorista m = new Motorista();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setCnh(rs.getString("cnh"));
                m.setTelefone(rs.getString("telefone"));
                lista.add(m);
            }
        }
        return lista;
    }
}