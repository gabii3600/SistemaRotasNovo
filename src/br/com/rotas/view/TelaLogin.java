package br.com.rotas.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TelaLogin extends JFrame {

    public TelaLogin() {
        setTitle("RotaFácil - Login");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Permite posicionar os elementos manualmente

        getContentPane().setBackground(new Color(248, 249, 250)); // Fundo cinza claro

        // Título/Logo
        JLabel lblLogo = new JLabel("RotaFácil");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 28));
        lblLogo.setForeground(new Color(0, 86, 179)); // Azul escuro
        lblLogo.setBounds(340, 50, 200, 40);
        add(lblLogo);

        JLabel lblBemVindo = new JLabel("Bem-vindo");
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 24));
        lblBemVindo.setBounds(150, 150, 200, 30);
        add(lblBemVindo);

        // Campo Usuário
        JLabel lblUsuario = new JLabel("Usuário");
        lblUsuario.setBounds(150, 210, 100, 20);
        add(lblUsuario);
        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 230, 300, 35);
        txtUsuario.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(txtUsuario);

        // Campo Senha
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setBounds(150, 280, 100, 20);
        add(lblSenha);
        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(150, 300, 300, 35);
        txtSenha.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(txtSenha);

        // Botão Entrar
        JButton btnEntrar= new JButton("Entrar");
        btnEntrar.setBounds(150, 360, 100, 40);
        btnEntrar.setBackground(new Color(33, 37, 41)); // Preto/Cinza escuro
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnEntrar);

        // Ação do Botão Entrar
        btnEntrar.addActionListener((ActionEvent e) -> {
            String usuario = txtUsuario.getText();
            String senha = new String(txtSenha.getPassword());

            // Simulação de Login (sem banco de dados)
            if (usuario.equals("admin") && senha.equals("1234")) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
                this.dispose(); // Fecha a tela de login
                try {
                    new TelaPrincipal().setVisible(true); // Abre o dashboard
                } catch (SQLException ex) {
                    Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
    
    // Método main provisório só para testar a tela
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));

    }
}

  