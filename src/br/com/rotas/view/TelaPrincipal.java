package br.com.rotas.view;



import br.com.rotas.dao.MotoristaDAO;
import br.com.rotas.dao.RotaDAO;
import br.com.rotas.dao.VeiculoDAO;
import br.com.rotas.dao.ViagemDAO;
import br.com.rotas.model.Motorista;
import br.com.rotas.model.Rota;
import br.com.rotas.model.Veiculo;
import br.com.rotas.model.Viagem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TelaPrincipal extends JFrame {

private JComboBox<Motorista> cbMotorista;
private JComboBox<Veiculo> cbVeiculo;
private JComboBox<Rota> cbRota;
private JPanel painelCentral;
private CardLayout cardLayout;
private JLabel lblNumViagens;
private JLabel lblNumVeiculos;
    
    public TelaPrincipal() throws SQLException {
        setTitle("RotaFácil - Painel de Controle");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- BARRA SUPERIOR (TopBar) ---
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(0, 86, 179)); // Azul
        topBar.setPreferredSize(new Dimension(0, 60));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblLogo = new JLabel("RotaFácil");
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setFont(new Font("Arial", Font.BOLD, 22));
        topBar.add(lblLogo, BorderLayout.WEST);

        JPanel painelUsuario = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelUsuario.setOpaque(false);
        JLabel lblUsuario = new JLabel("Olá, Operador Gabriel   ");
        lblUsuario.setForeground(Color.WHITE);
        
        JButton btnSair = new JButton("SAIR");
        btnSair.setBackground(new Color(220, 53, 69)); // Vermelho
        btnSair.setForeground(Color.WHITE);
        btnSair.setBorderPainted(false);
        btnSair.addActionListener(e -> {
            this.dispose();
            new TelaLogin().setVisible(true);
        });

        painelUsuario.add(lblUsuario);
        painelUsuario.add(btnSair);
        topBar.add(painelUsuario, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // --- MENU LATERAL (Sidebar) ---
        JPanel menuLateral = new JPanel();
        menuLateral.setBackground(new Color(240, 242, 245));
        menuLateral.setPreferredSize(new Dimension(200, 0));
        menuLateral.setLayout(new BoxLayout(menuLateral, BoxLayout.Y_AXIS));
        menuLateral.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel lblEquipe = new JLabel("Operador Gabriel");
        lblEquipe.setFont(new Font("Arial", Font.BOLD, 14));
        lblEquipe.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuLateral.add(lblEquipe);
        menuLateral.add(Box.createRigidArea(new Dimension(0, 30)));

        // Botões do Menu
        JButton btnInicio = criarBotaoMenu("Início");
        JButton btnViagens = criarBotaoMenu("Viagens");
        JButton btnVeiculos = criarBotaoMenu("Veículos");
        JButton btnRotas = criarBotaoMenu("Rotas");
        JButton btnMotoristas = criarBotaoMenu("Motoristas");

        menuLateral.add(btnInicio);
        menuLateral.add(btnViagens);
        menuLateral.add(btnVeiculos);
        menuLateral.add(btnRotas);
        menuLateral.add(btnMotoristas);
        add(menuLateral, BorderLayout.WEST);

        // --- PAINEL CENTRAL (Onde as telas vão mudar) ---
        cardLayout = new CardLayout();
        painelCentral = new JPanel(cardLayout);
        painelCentral.setBackground(Color.WHITE);
        painelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Criando as telas (Painéis) que ficarão dentro do centro
        JPanel painelInicio = criarPainelInicio();
        JPanel painelViagens = criarPainelViagens(); 
        JPanel painelVeiculos = criarPainelVeiculos(); // NOVA TELA
        JPanel painelRotas = criarPainelRotas();       // NOVA TELA
        JPanel painelMotoristas = criarPainelMotoristas();
        
        painelCentral.add(painelInicio, "TelaInicio");
        painelCentral.add(painelViagens, "TelaViagens");
        painelCentral.add(painelVeiculos, "TelaVeiculos"); // Adicionando ao CardLayout
        painelCentral.add(painelRotas, "TelaRotas");
        painelCentral.add(painelMotoristas, "TelaMotoristas");// Adicionando ao CardLayout
        add(painelCentral, BorderLayout.CENTER);

        // --- AÇÕES DOS BOTÕES DO MENU (Navegação) ---
                btnInicio.addActionListener(e -> {
            atualizarDashboard();
            cardLayout.show(painelCentral, "TelaInicio");
        });
        btnViagens.addActionListener(e -> { carregarCombos();
    cardLayout.show(painelCentral, "TelaViagens");
});
        btnVeiculos.addActionListener(e -> cardLayout.show(painelCentral, "TelaVeiculos")); // Navega para Veículos
        btnRotas.addActionListener(e -> cardLayout.show(painelCentral, "TelaRotas"));
        
        btnMotoristas.addActionListener(e -> cardLayout.show(painelCentral, "TelaMotoristas"));// Navega para Rotas
    
    atualizarDashboard(); 
    }

    
    private JButton criarBotaoMenu(String texto) {
        JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(180, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return btn;
    }

    private JPanel criarPainelInicio() {
        JPanel painel = new JPanel(new GridLayout(2, 2, 20, 20));
        painel.setBackground(Color.WHITE);

        JPanel card1 = new JPanel(new BorderLayout());
        card1.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        card1.add(new JLabel("Viagens Hoje"), BorderLayout.NORTH);
        lblNumViagens = new JLabel("0"); // <-- Cria a variável do número
        lblNumViagens.setFont(new Font("Arial", Font.BOLD, 36));
        card1.add(lblNumViagens, BorderLayout.CENTER);
        painel.add(card1);

        JPanel card2 = new JPanel(new BorderLayout());
        card2.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        card2.add(new JLabel("Veículos"), BorderLayout.NORTH);
        lblNumVeiculos = new JLabel("0"); // <-- Cria a variável do número
        lblNumVeiculos.setFont(new Font("Arial", Font.BOLD, 36));
        card2.add(lblNumVeiculos, BorderLayout.CENTER);
        painel.add(card2);

        JPanel card3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        card3.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        card3.add(new JLabel("Ações Rápidas: "));
        JButton btnNovaViagem = new JButton("+ Nova Viagem");
        btnNovaViagem.setBackground(new Color(0, 86, 179));
        btnNovaViagem.setForeground(Color.WHITE);
        btnNovaViagem.addActionListener(e -> cardLayout.show(painelCentral, "TelaViagens"));
        card3.add(btnNovaViagem);
        painel.add(card3);

        return painel;
    }
    
        private void atualizarDashboard() {
        try {
            VeiculoDAO veiculoDAO = new VeiculoDAO();
            ViagemDAO viagemDAO = new ViagemDAO();
            
            int qtdVeiculos = veiculoDAO.contar();
            int qtdViagens = viagemDAO.contar();
            
            lblNumViagens.setText(String.valueOf(qtdViagens));
            lblNumVeiculos.setText(String.valueOf(qtdVeiculos));
            
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar dashboard: " + ex.getMessage());
        }
    }

        private JPanel criarPainelViagens() {
        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Registrar nova viagem");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(20, 20, 300, 30);
        painel.add(lblTitulo);

        // --- MOTORISTA ---
        JLabel lblMotorista = new JLabel("Motorista *");
        lblMotorista.setBounds(20, 80, 100, 20);
        painel.add(lblMotorista);
        
        // Note que NÃO tem "JComboBox<Motorista>" na frente. É apenas a variável global!
        cbMotorista = new JComboBox<>();
        cbMotorista.setBounds(20, 100, 400, 30);
        painel.add(cbMotorista);

        // --- VEÍCULO ---
        JLabel lblVeiculo = new JLabel("Veículo *");
        lblVeiculo.setBounds(20, 150, 100, 20);
        painel.add(lblVeiculo);
        
        cbVeiculo = new JComboBox<>();
        cbVeiculo.setBounds(20, 170, 400, 30);
        painel.add(cbVeiculo);

        // --- ROTA ---
        JLabel lblRota = new JLabel("Rota *");
        lblRota.setBounds(20, 220, 100, 20);
        painel.add(lblRota);
        
        cbRota = new JComboBox<>();
        cbRota.setBounds(20, 240, 400, 30);
        painel.add(cbRota);

        // (A busca no banco foi removida daqui, pois agora é o carregarCombos() que faz isso)

        // --- BOTÃO SALVAR ---
        JButton btnSalvar = new JButton("Registrar viagem");
        btnSalvar.setBounds(20, 300, 150, 40);
        btnSalvar.setBackground(new Color(33, 37, 41));
        btnSalvar.setForeground(Color.WHITE);
        
        btnSalvar.addActionListener(e -> {
            Motorista mSelecionado = (Motorista) cbMotorista.getSelectedItem();
            Veiculo vSelecionado = (Veiculo) cbVeiculo.getSelectedItem();
            Rota rSelecionada = (Rota) cbRota.getSelectedItem();

            if (mSelecionado == null || vSelecionado == null || rSelecionada == null) {
                JOptionPane.showMessageDialog(this, "Selecione todos os campos!");
                return;
            }

            try {
                // Cria a viagem
                Viagem viagem = new Viagem();
                viagem.setData(LocalDate.now()); // Pega a data de hoje
                viagem.setMotorista(mSelecionado);
                viagem.setVeiculo(vSelecionado);
                viagem.setRota(rSelecionada);

                // Salva no banco
                ViagemDAO dao = new ViagemDAO();
                dao.cadastrar(viagem);

                JOptionPane.showMessageDialog(this, "Viagem registrada no banco com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro real ao salvar: " + ex.getMessage());
            }
        });
        
        painel.add(btnSalvar);

        return painel;
    }
    

    
    // --- NOVA TELA DE VEÍCULOS ---
    private JPanel criarPainelVeiculos() {
        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Gerenciar Veículos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(20, 20, 300, 30);
        painel.add(lblTitulo);

        JLabel lblPlaca = new JLabel("Placa do Veículo *");
        lblPlaca.setBounds(20, 80, 150, 20);
        painel.add(lblPlaca);
        JTextField txtPlaca = new JTextField();
        txtPlaca.setBounds(20, 100, 200, 30);
        painel.add(txtPlaca);

        JLabel lblModelo = new JLabel("Modelo *");
        lblModelo.setBounds(240, 80, 150, 20);
        painel.add(lblModelo);
        JTextField txtModelo = new JTextField();
        txtModelo.setBounds(240, 100, 200, 30);
        painel.add(txtModelo);

        JButton btnSalvar = new JButton("Cadastrar Veículo");
        btnSalvar.setBounds(20, 160, 180, 40);
        btnSalvar.setBackground(new Color(33, 37, 41));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.addActionListener(e -> {
    try {
        Veiculo v = new Veiculo();
        v.setPlaca(txtPlaca.getText());
        v.setModelo(txtModelo.getText());
        v.setCapacidade(45); // Valor fixo para teste

        VeiculoDAO dao = new VeiculoDAO();
        dao.cadastrar(v); // AGORA VAI PRO BANCO!

        JOptionPane.showMessageDialog(this, "Veículo salvo no banco de dados com sucesso!");
        txtPlaca.setText("");
        txtModelo.setText("");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
    }
});

painel.add(btnSalvar);        
        
        return painel;
    }

    // --- NOVA TELA DE ROTAS ---
    private JPanel criarPainelRotas() {
        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Gerenciar Rotas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(20, 20, 300, 30);
        painel.add(lblTitulo);

        JLabel lblOrigem = new JLabel("Origem *");
        lblOrigem.setBounds(20, 80, 150, 20);
        painel.add(lblOrigem);
        JTextField txtOrigem = new JTextField();
        txtOrigem.setBounds(20, 100, 200, 30);
        painel.add(txtOrigem);

        JLabel lblDestino = new JLabel("Destino *");
        lblDestino.setBounds(240, 80, 150, 20);
        painel.add(lblDestino);
        JTextField txtDestino = new JTextField();
        txtDestino.setBounds(240, 100, 200, 30);
        painel.add(txtDestino);

        JButton btnSalvar = new JButton("Cadastrar Rota");
        btnSalvar.setBounds(20, 160, 180, 40);
        btnSalvar.setBackground(new Color(33, 37, 41));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.addActionListener(e -> {
    try {
        Rota r = new Rota();
        r.setOrigem(txtOrigem.getText());
        r.setDestino(txtDestino.getText());
        r.setDistanciaKm(10.0); // Valor fixo

        RotaDAO dao = new RotaDAO();
        dao.cadastrar(r); // AGORA VAI PRO BANCO!

        JOptionPane.showMessageDialog(this, "Rota salva no banco de dados com sucesso!");
        txtOrigem.setText("");
        txtDestino.setText("");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
    }
});

painel.add(btnSalvar);

        return painel;
    }

        private JPanel criarPainelMotoristas() {
        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Gerenciar Motoristas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(20, 20, 300, 30);
        painel.add(lblTitulo);

        JLabel lblNome = new JLabel("Nome *");
        lblNome.setBounds(20, 80, 100, 20);
        painel.add(lblNome);
        JTextField txtNome = new JTextField();
        txtNome.setBounds(20, 100, 200, 30);
        painel.add(txtNome);

        JLabel lblCnh = new JLabel("CNH *");
        lblCnh.setBounds(240, 80, 100, 20);
        painel.add(lblCnh);
        JTextField txtCnh = new JTextField();
        txtCnh.setBounds(240, 100, 200, 30);
        painel.add(txtCnh);

        JLabel lblTelefone = new JLabel("Telefone");
        lblTelefone.setBounds(20, 150, 100, 20);
        painel.add(lblTelefone);
        JTextField txtTelefone = new JTextField();
        txtTelefone.setBounds(20, 170, 200, 30);
        painel.add(txtTelefone);

        JButton btnSalvar = new JButton("Cadastrar Motorista");
        btnSalvar.setBounds(20, 230, 180, 40);
        btnSalvar.setBackground(new Color(33, 37, 41));
        btnSalvar.setForeground(Color.WHITE);
        
        btnSalvar.addActionListener(e -> {
            try {
                Motorista m = new Motorista();
                m.setNome(txtNome.getText());
                m.setCnh(txtCnh.getText());
                m.setTelefone(txtTelefone.getText());

                MotoristaDAO dao = new MotoristaDAO();
                dao.cadastrar(m);

                JOptionPane.showMessageDialog(this, "Motorista salvo no banco de dados com sucesso!");
                txtNome.setText("");
                txtCnh.setText("");
                txtTelefone.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
            }
        });

        painel.add(btnSalvar);
        return painel;
    }
    
    private void carregarCombos() {
        try {
            // Limpa os combos antigos
            cbMotorista.removeAllItems();
            cbVeiculo.removeAllItems();
            cbRota.removeAllItems();

            // Busca os novos do banco
            MotoristaDAO motoristaDAO = new MotoristaDAO();
            for (Motorista m : motoristaDAO.listar()) {
                cbMotorista.addItem(m);
            }

            VeiculoDAO veiculoDAO = new VeiculoDAO();
            for (Veiculo v : veiculoDAO.listar()) {
                cbVeiculo.addItem(v);
            }

            RotaDAO rotaDAO = new RotaDAO();
            for (Rota r : rotaDAO.listar()) {
                cbRota.addItem(r);
            }
            
        } catch (SQLException ex) { // <--- O 'try' precisa ser fechado com '}' ANTES do catch
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + ex.getMessage());
        }
      }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new TelaPrincipal().setVisible(true);
            } catch (SQLException ex) {
                Logger.getLogger(TelaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
             }); 
    } 
} 