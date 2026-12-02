package br.com.rotas;

import br.com.rotas.model.*;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GerenciadorRotas gerenciador = new GerenciadorRotas();

        gerenciador.cadastrarMotorista(
                new Motorista(0, "João Silva", "12345678900", "11-9999-1111"));
        gerenciador.cadastrarMotorista(
                new Motorista(0, "Maria Souza", "98765432100", "11-9999-2222"));

        gerenciador.cadastrarVeiculo(
                new Veiculo(0, "ABC-1234", "Ônibus Urbano", 45));
        gerenciador.cadastrarVeiculo(
                new Veiculo(0, "XYZ-5678", "Van Executiva", 15));

        gerenciador.cadastrarRota(
                new Rota(0, "Terminal Central", "Universidade", 12.5));
        gerenciador.cadastrarRota(
                new Rota(0, "Bairro Norte", "Centro", 8.3));
        gerenciador.cadastrarRota(
                new Rota(0, "Aeroporto", "Hotel Central", 25.0));

        System.out.println(">>> Protótipo: Registrando viagens <<<");

        gerenciador.registrarViagem(new Viagem(
                0, LocalDate.now(),
                gerenciador.buscarMotorista(1),
                gerenciador.buscarVeiculo(1),
                gerenciador.buscarRota(1)));

        gerenciador.registrarViagem(new Viagem(
                0, LocalDate.now().plusDays(1),
                gerenciador.buscarMotorista(2),
                gerenciador.buscarVeiculo(2),
                gerenciador.buscarRota(3)));

        try (Scanner sc = new Scanner(System.in)) {
            int opcao;
            
            do {
                System.out.println("\n===== SISTEMA DE ROTAS DE TRANSPORTES =====");
                System.out.println("1 - Listar motoristas");
                System.out.println("2 - Listar veículos");
                System.out.println("3 - Listar rotas");
                System.out.println("4 - Listar viagens");
                System.out.println("5 - Registrar nova viagem");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                
                opcao = sc.nextInt();
                sc.nextLine();
                
                switch (opcao) {
                    case 1 -> gerenciador.listarMotoristas();
                    case 2 -> gerenciador.listarVeiculos();
                    case 3 -> gerenciador.listarRotas();
                    case 4 -> gerenciador.listarViagens();
                    case 5 -> {
                        System.out.print("ID do motorista: ");
                        int idM = sc.nextInt();
                        System.out.print("ID do veículo: ");
                        int idV = sc.nextInt();
                        System.out.print("ID da rota: ");
                        int idR = sc.nextInt();
                        sc.nextLine();
                        
                        Motorista m = gerenciador.buscarMotorista(idM);
                        Veiculo   v = gerenciador.buscarVeiculo(idV);
                        Rota      r = gerenciador.buscarRota(idR);
                        
                        if (m == null || v == null || r == null) {
                            System.out.println("⚠ Motorista, veículo ou rota inválidos!");
                        } else {
                            gerenciador.registrarViagem(
                                    new Viagem(0, LocalDate.now(), m, v, r));
                            System.out.println("✔ Viagem registrada com sucesso!");
                        }
                    }
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("⚠ Opção inválida!");
                }
                
            } while (opcao != 0);
        }
    }
}
