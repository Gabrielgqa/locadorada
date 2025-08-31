import service.LocadoraImpl;
import service.ServicoLocacao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ServicoLocacao locadora = new LocadoraImpl();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- ADA LocateCar - Menu ---");
            System.out.println("1. Cadastrar veículo");
            System.out.println("2. Alterar veículo");
            System.out.println("3. Buscar veículo por nome");
            System.out.println("4. Cadastrar cliente");
            System.out.println("5. Alterar cliente");
            System.out.println("6. Alugar veículo");
            System.out.println("7. Devolver veículo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa, modelo e tipo (PEQUENO, MEDIO, SUV) separados por vírgula: ");
                    String[] veiculoData = scanner.nextLine().split(",");
                    if (veiculoData.length == 3) {
                        locadora.cadastrarVeiculo(veiculoData[0].trim(), veiculoData[1].trim(), veiculoData[2].trim());
                    } else {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo, novo modelo e novo tipo (PEQUENO, MEDIO, SUV) separados por vírgula: ");
                    String[] veiculoAlteracao = scanner.nextLine().split(",");
                    if (veiculoAlteracao.length == 3) {
                        locadora.alterarVeiculo(veiculoAlteracao[0].trim(), veiculoAlteracao[1].trim(), veiculoAlteracao[2].trim());
                    } else {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 3:
                    System.out.print("Digite parte do nome/modelo do veículo: ");
                    locadora.buscarVeiculoPorNome(scanner.nextLine());
                    break;
                case 4:
                    System.out.print("Digite o tipo de cliente (1-PF, 2-PJ), nome e documento (CPF/CNPJ) separados por vírgula: ");
                    String[] clienteData = scanner.nextLine().split(",");
                    if (clienteData.length == 3) {
                        locadora.cadastrarCliente(clienteData[1].trim(), clienteData[2].trim(), clienteData[0].trim());
                    } else {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 5:
                    System.out.print("Digite o documento e o novo nome separados por vírgula: ");
                    String[] clienteAlteracao = scanner.nextLine().split(",");
                    if (clienteAlteracao.length == 2) {
                        locadora.alterarCliente(clienteAlteracao[0].trim(), clienteAlteracao[1].trim());
                    } else {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 6:
                    System.out.print("Digite o documento do cliente e a placa do veículo separados por vírgula: ");
                    String[] aluguelData = scanner.nextLine().split(",");
                    if (aluguelData.length == 2) {
                        locadora.alugarVeiculo(aluguelData[0].trim(), aluguelData[1].trim());
                    } else {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case 7:
                    System.out.print("Digite a placa do veículo a ser devolvido: ");
                    locadora.devolverVeiculo(scanner.nextLine());
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}