package service;

import domain.Cliente;
import domain.PessoaFisica;
import domain.PessoaJuridica;
import domain.Veiculo;
import repository.Repositorio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;

public class LocadoraImpl implements ServicoLocacao {
    private final Repositorio<Veiculo> gerenciadorVeiculos = new Repositorio<>();
    private final Repositorio<Cliente> gerenciadorClientes = new Repositorio<>();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void cadastrarVeiculo(String placa, String modelo, String tipo) {
        if (gerenciadorVeiculos.buscar(v -> v.getPlaca().equalsIgnoreCase(placa)) != null) {
            System.out.println("Erro: Veículo com a placa " + placa + " já cadastrado.");
            return;
        }

        double valorDiaria;
        switch (tipo.toUpperCase()) {
            case "PEQUENO": valorDiaria = 100.0; break;
            case "MEDIO": valorDiaria = 150.0; break;
            case "SUV": valorDiaria = 200.0; break;
            default:
                System.out.println("Tipo de veículo inválido. Cadastro cancelado.");
                return;
        }

        gerenciadorVeiculos.adicionar(new Veiculo(placa, modelo, tipo, valorDiaria));
        System.out.println("Veículo cadastrado com sucesso!");
    }

    @Override
    public void alterarVeiculo(String placa, String novoModelo, String novoTipo) {
        Veiculo veiculo = gerenciadorVeiculos.buscar(v -> v.getPlaca().equalsIgnoreCase(placa));
        if (veiculo == null) {
            System.out.println("Veículo não encontrado.");
            return;
        }

        if (novoModelo != null && !novoModelo.isEmpty()) {
            veiculo.setModelo(novoModelo);
        }
        if (novoTipo != null && !novoTipo.isEmpty()) {
            switch (novoTipo.toUpperCase()) {
                case "PEQUENO": veiculo.setValorDiaria(100.0); break;
                case "MEDIO": veiculo.setValorDiaria(150.0); break;
                case "SUV": veiculo.setValorDiaria(200.0); break;
                default: System.out.println("Tipo inválido. Mantendo tipo e valor anteriores.");
            }
            veiculo.setTipo(novoTipo.toUpperCase());
        }

        System.out.println("Veículo alterado com sucesso!");
    }

    @Override
    public void buscarVeiculoPorNome(String parteNome) {
        var encontrados = gerenciadorVeiculos.buscarTodos(v -> v.getModelo().toLowerCase().contains(parteNome.toLowerCase()));
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum veículo encontrado com esse nome.");
        } else {
            System.out.println("Veículos encontrados:");
            encontrados.forEach(System.out::println);
        }
    }

    @Override
    public void cadastrarCliente(String nome, String documento, String tipo) {
        if (gerenciadorClientes.buscar(c -> c.getDocumento().equalsIgnoreCase(documento)) != null) {
            System.out.println("Erro: Cliente com o documento " + documento + " já cadastrado.");
            return;
        }
        if ("1".equals(tipo)) {
            gerenciadorClientes.adicionar(new PessoaFisica(nome, documento));
        } else if ("2".equals(tipo)) {
            gerenciadorClientes.adicionar(new PessoaJuridica(nome, documento));
        } else {
            System.out.println("Tipo de cliente inválido.");
            return;
        }
        System.out.println("Cliente cadastrado com sucesso!");
    }

    @Override
    public void alterarCliente(String documento, String novoNome) {
        Cliente cliente = gerenciadorClientes.buscar(c -> c.getDocumento().equalsIgnoreCase(documento));
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        cliente.setNome(novoNome);
        System.out.println("Cliente alterado com sucesso!");
    }

    private double calcularValorTotal(long dias, Veiculo veiculo, Cliente cliente) {
        double valorTotal = dias * veiculo.getValorDiaria();
        double desconto = 0;

        if (cliente instanceof PessoaFisica && dias > 5) {
            desconto = valorTotal * 0.05;
        } else if (cliente instanceof PessoaJuridica && dias > 3) {
            desconto = valorTotal * 0.10;
        }

        valorTotal -= desconto;
        System.out.println("Desconto aplicado: R$ " + String.format("%.2f", desconto));
        return valorTotal;
    }

    @Override
    public void alugarVeiculo(String documentoCliente, String placaVeiculo) {
        Veiculo veiculo = gerenciadorVeiculos.buscar(v -> v.getPlaca().equalsIgnoreCase(placaVeiculo));
        Cliente cliente = gerenciadorClientes.buscar(c -> c.getDocumento().equalsIgnoreCase(documentoCliente));

        if (veiculo == null || cliente == null) {
            System.out.println("Erro: Veículo ou cliente não encontrado.");
            return;
        }

        if (!veiculo.disponivel()) {
            System.out.println("Erro: Este veículo já está alugado.");
            return;
        }

        veiculo.setDisponivel(false);
        System.out.println("Veículo alugado com sucesso para " + cliente.getNome() + ".");
        System.out.println("Data e hora de aluguel: " + LocalDateTime.now());
    }

    @Override
    public void devolverVeiculo(String placaVeiculo) {
        Veiculo veiculo = gerenciadorVeiculos.buscar(v -> v.getPlaca().equalsIgnoreCase(placaVeiculo));
        if (veiculo == null || veiculo.disponivel()) {
            System.out.println("Erro: Veículo não alugado ou não encontrado.");
            return;
        }

        System.out.print("Digite o CPF ou CNPJ do cliente que alugou o veículo: ");
        String documentoCliente = scanner.nextLine();
        Cliente cliente = gerenciadorClientes.buscar(c -> c.getDocumento().equalsIgnoreCase(documentoCliente));
        if (cliente == null) {
            System.out.println("Cliente não encontrado. Sem desconto.");
        }

        System.out.print("Digite a data e hora do aluguel (ex: 2025-08-31T10:30): ");
        LocalDateTime dataAluguel = LocalDateTime.parse(scanner.nextLine());
        LocalDateTime dataDevolucao = LocalDateTime.now();

        Duration duracao = Duration.between(dataAluguel, dataDevolucao);
        long dias = duracao.toHours() / 24;
        if (duracao.toHours() % 24 > 0) {
            dias++;
        }

        double valorTotal = calcularValorTotal(dias, veiculo, cliente);

        veiculo.setDisponivel(true);
        System.out.println("Devolução realizada com sucesso!");
        System.out.println("Tempo de aluguel: " + dias + " diárias.");
        System.out.println("Valor total a pagar: R$ " + String.format("%.2f", valorTotal));
    }
}
