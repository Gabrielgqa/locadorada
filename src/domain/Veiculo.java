package domain;

public class Veiculo {
    private String placa;
    private String modelo;
    private String tipo;
    private double valorDiaria;
    private boolean disponivel;

    public Veiculo(String placa, String modelo, String tipo, double valorDiaria) {
        this.placa = placa;
        this.modelo = modelo;
        this.tipo = tipo;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }
    public double getValorDiaria() { return valorDiaria; }
    public boolean disponivel() { return disponivel; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setValorDiaria(double valorDiaria) { this.valorDiaria = valorDiaria; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return "Veículo: " + modelo + " | Placa: " + placa + " | Tipo: " + tipo + " | Valor Diária: R$ " + valorDiaria + " | Disponivel: " + (disponivel ? "Sim" : "Não");
    }
}