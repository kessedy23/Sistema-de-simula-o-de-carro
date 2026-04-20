package com.sistemas_simulacao;

public class Moto extends Veiculo {

    private int cilindradas;

    public Moto(String marca, String modelo) {
        super(marca, modelo);
        this.cilindradas = 150;
    }

    public Moto(String marca, String modelo, double velocidadeInicial) {
        super(marca, modelo, velocidadeInicial);
        this.cilindradas = 150;
    }

    public Moto(String marca, String modelo, int cilindradas) {
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() { return cilindradas; }
    public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

    @Override
    public void acelerar() {
        if (getCombustivel() <= 0) {
            System.out.println("[ERRO] " + getMarca() + " " + getModelo() + " sem combustível!");
            return;
        }
        setVelocidade(getVelocidade() + 15);
        setCombustivel(getCombustivel() - 0.3);
    }

    @Override
    public void ligar() {
        System.out.println(getMarca() + " " + getModelo() + " (Moto) ligada no modo padrão.");
    }

    public void ligar(String modo) {
        System.out.println(getMarca() + " " + getModelo() + " (Moto) ligada no modo " + modo + ".");
    }

    @Override
    public double calcularConsumo() {
        return 20.0;
    }

    @Override
    public void exibirStatus() {
        System.out.println("Moto: " + getMarca() + " " + getModelo() +
                " | Cilindradas: " + cilindradas + "cc" +
                " | Velocidade: " + getVelocidade() + " km/h" +
                " | Combustível: " + getCombustivel() + "L" +
                " | Consumo: " + calcularConsumo() + " km/L");
    }

    @Override
    public String toString() {
        return "Moto: " + getMarca() + " " + getModelo() + " - Velocidade: " + getVelocidade() + " km/h";
    }
}
