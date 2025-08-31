package service;

public interface ServicoLocacao {
    void cadastrarVeiculo(String placa, String modelo, String tipo);
    void alterarVeiculo(String placa, String novoModelo, String novoTipo);
    void buscarVeiculoPorNome(String parteNome);
    void cadastrarCliente(String nome, String documento, String tipo);
    void alterarCliente(String documento, String novoNome);
    void alugarVeiculo(String documentoCliente, String placaVeiculo);
    void devolverVeiculo(String placaVeiculo);
}
