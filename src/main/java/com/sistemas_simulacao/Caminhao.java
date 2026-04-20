package com.sistemas_simulacao;

public class Caminhao extends Veiculo {

    private double capacidadeCarga;

    public Caminhao(String marca, String modelo) {
        super(marca, modelo);
        this.capacidadeCarga = 10000;
    }

    public Caminhao(String marca, String modelo, double velocidadeInicial) {
        super(marca, modelo, velocidadeInicial);
        this.capacidadeCarga = 10000;
    }

    public Caminhao(String marca, String modelo, double velocidadeInicial, double capacidadeCarga) {
        super(marca, modelo, velocidadeInicial);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    @Override
    public void acelerar() {
        if (getCombustivel() <= 0) {
            System.out.println("[ERRO] " + getMarca() + " " + getModelo() + " sem combustível!");
            return;
        }
        setVelocidade(getVelocidade() + 5);
        setCombustivel(getCombustivel() - 2.0);
    }

    @Override
    public void ligar() {
        System.out.println(getMarca() + " " + getModelo() + " (Caminhão) ligado no modo padrão.");
    }

    public void ligar(String modo) {
        System.out.println(getMarca() + " " + getModelo() + " (Caminhão) ligado no modo " + modo + ".");
    }

    @Override
    public double calcularConsumo() {
        return 4.0;
    }

    @Override
    public void exibirStatus() {
        System.out.println("Caminhão: " + getMarca() + " " + getModelo() +
                " | Carga máx: " + capacidadeCarga + "kg" +
                " | Velocidade: " + getVelocidade() + " km/h" +
                " | Combustível: " + getCombustivel() + "L" +
                " | Consumo: " + calcularConsumo() + " km/L");
    }

    @Override
    public String toString() {
        return "Caminhão: " + getMarca() + " " + getModelo() + " - Velocidade: " + getVelocidade() + " km/h";
    }
}
