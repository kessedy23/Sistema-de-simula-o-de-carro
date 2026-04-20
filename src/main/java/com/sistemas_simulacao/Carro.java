package com.sistemas_simulacao;

public class Carro extends Veiculo {

    private int numeroDePortas;

    public Carro(String marca, String modelo) {
        super(marca, modelo);
        this.numeroDePortas = 4;
    }

    public Carro(String marca, String modelo, double velocidadeInicial) {
        super(marca, modelo, velocidadeInicial);
        this.numeroDePortas = 4;
    }

    public Carro(String marca, String modelo, int numeroDePortas) {
        super(marca, modelo);
        this.numeroDePortas = numeroDePortas;
    }

    public int getNumeroDePortas() { return numeroDePortas; }
    public void setNumeroDePortas(int numeroDePortas) { this.numeroDePortas = numeroDePortas; }

    @Override
    public void acelerar() {
        if (getCombustivel() <= 0) {
            System.out.println("[ERRO] " + getMarca() + " " + getModelo() + " sem combustível!");
            return;
        }
        setVelocidade(getVelocidade() + 10);
        setCombustivel(getCombustivel() - 0.5);
    }

    @Override
    public void ligar() {
        System.out.println(getMarca() + " " + getModelo() + " (Carro) ligado no modo padrão.");
    }

    public void ligar(String modo) {
        System.out.println(getMarca() + " " + getModelo() + " (Carro) ligado no modo " + modo + ".");
    }

    @Override
    public double calcularConsumo() {
        return 12.0;
    }

    @Override
    public void exibirStatus() {
        System.out.println("Carro: " + getMarca() + " " + getModelo() +
                " | Portas: " + numeroDePortas +
                " | Velocidade: " + getVelocidade() + " km/h" +
                " | Combustível: " + getCombustivel() + "L" +
                " | Consumo: " + calcularConsumo() + " km/L");
    }

    @Override
    public String toString() {
        return "Carro: " + getMarca() + " " + getModelo() + " - Velocidade: " + getVelocidade() + " km/h";
    }
}
