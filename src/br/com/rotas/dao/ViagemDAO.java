package br.com.rotas.dao;

import br.com.rotas.factory.Conexao;
import br.com.rotas.model.Viagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.ResultSet;

public class ViagemDAO {

    public int contar() throws SQLException {
        String sql = "SELECT COUNT(*) FROM viagem";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }    
    
    // Método responsável por salvar a viagem no banco de dados
    public void cadastrar(Viagem v) throws SQLException {
        // O comando SQL insere a data e os IDs das chaves estrangeiras
        String sql = "INSERT INTO viagem (data, motorista_id, veiculo_id, rota_id) VALUES (?, ?, ?, ?)";
        
        
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // 1. Converte a data do Java (LocalDate) para o formato do SQL (Date)
            stmt.setDate(1, Date.valueOf(v.getData()));
            
            // 2. Pega os IDs dos objetos que o usuário selecionou na tela
            stmt.setInt(2, v.getMotorista().getId());
            stmt.setInt(3, v.getVeiculo().getId());
            stmt.setInt(4, v.getRota().getId());
            
            // 3. Executa o comando no banco
            stmt.executeUpdate();
        }
    }
}
