package com.sistemas_simulacao;

import java.util.Objects;

public class Veiculo {

    private String marca;
    private String modelo;
    private double velocidade;
    private String placa;
    private double combustivel;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = 0;
        this.combustivel = 0;
    }

    public Veiculo(String marca, String modelo, double velocidadeInicial) {
        this(marca, modelo);
        this.velocidade = velocidadeInicial;
    }

    // Getters e Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getVelocidade() { return velocidade; }
    public void setVelocidade(double velocidade) { this.velocidade = velocidade; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public double getCombustivel() { return combustivel; }
    public void setCombustivel(double combustivel) { this.combustivel = combustivel; }

    // Acelerar
    public void acelerar() {
        if (combustivel <= 0) {
            System.out.println("[ERRO] " + marca + " " + modelo + " sem combustível! Abasteça antes de acelerar.");
            return;
        }
        this.velocidade += 10;
        this.combustivel -= 0.5;
    }

    public void acelerar(int incremento) {
        if (combustivel <= 0) {
            System.out.println("[ERRO] " + marca + " " + modelo + " sem combustível! Abasteça antes de acelerar.");
            return;
        }
        this.velocidade += incremento;
        this.combustivel -= (incremento * 0.05);
    }

    // Frear
    public void frear() {
        this.velocidade = Math.max(0, this.velocidade - 10);
    }

    public void frear(int decremento) {
        this.velocidade = Math.max(0, this.velocidade - decremento);
    }

    // Ligar
    public void ligar() {
        System.out.println(marca + " " + modelo + " ligado no modo padrão.");
    }

    // Abastecer
    public void abastecer(double litros) {
        this.combustivel += litros;
        System.out.println(marca + " " + modelo + " abastecido com " + litros + "L. Total: " + combustivel + "L.");
    }

    public void abastecer(double litros, String tipoCombustivel) {
        this.combustivel += litros;
        System.out.println(marca + " " + modelo + " abastecido com " + litros + "L de " + tipoCombustivel + ". Total: " + combustivel + "L.");
    }

    // Interagir
    public void interagir(Veiculo outro) {
        System.out.println(this.marca + " " + this.modelo + " interagindo com " + outro.getMarca() + " " + outro.getModelo() + ".");
    }

    public void interagir(Caminhao c) {
        if (this.velocidade > c.getVelocidade()) {
            System.out.println(this.marca + " " + this.modelo + " ultrapassou o caminhão " + c.getMarca() + " " + c.getModelo() + "!");
        } else {
            System.out.println(this.marca + " " + this.modelo + " reduziu a velocidade para evitar colisão com o caminhão " + c.getMarca() + " " + c.getModelo() + ".");
            this.frear(20);
        }
    }

    // Calcular consumo (km/L)
    public double calcularConsumo() {
        return 12.0;
    }

    // Status
    public void exibirStatus() {
        System.out.println("Veículo: " + marca + " " + modelo +
                " | Velocidade: " + velocidade + " km/h" +
                " | Combustível: " + combustivel + "L" +
                " | Consumo: " + calcularConsumo() + " km/L");
    }

    @Override
    public String toString() {
        return "Veículo: " + marca + " " + modelo + " - Velocidade: " + velocidade + " km/h";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Veiculo)) return false;
        Veiculo outro = (Veiculo) obj;
        return Objects.equals(this.placa, outro.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }
}
