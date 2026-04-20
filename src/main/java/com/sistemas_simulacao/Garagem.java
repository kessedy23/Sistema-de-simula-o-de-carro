package com.sistemas_simulacao;

public class Garagem {

    private Veiculo[] vagas;
    private int ocupadas;

    public Garagem(int capacidade) {
        this.vagas = new Veiculo[capacidade];
        this.ocupadas = 0;
    }

    public void estacionar(Carro c) {
        if (ocupadas >= vagas.length) {
            System.out.println("[ERRO] Garagem cheia! Não é possível estacionar o carro " + c.getMarca() + " " + c.getModelo() + ".");
            return;
        }
        vagas[ocupadas++] = c;
        System.out.println("Carro " + c.getMarca() + " " + c.getModelo() + " estacionado. Vagas ocupadas: " + ocupadas + "/" + vagas.length);
    }

    public void estacionar(Moto m) {
        if (ocupadas >= vagas.length) {
            System.out.println("[ERRO] Garagem cheia! Não é possível estacionar a moto " + m.getMarca() + " " + m.getModelo() + ".");
            return;
        }
        vagas[ocupadas++] = m;
        System.out.println("Moto " + m.getMarca() + " " + m.getModelo() + " estacionada. Vagas ocupadas: " + ocupadas + "/" + vagas.length);
    }

    public void listarVeiculos() {
        System.out.println("\n--- Veículos na Garagem (" + ocupadas + "/" + vagas.length + ") ---");
        if (ocupadas == 0) {
            System.out.println("Garagem vazia.");
            return;
        }
        for (int i = 0; i < ocupadas; i++) {
            System.out.println("  [" + (i + 1) + "] " + vagas[i]);
        }
        System.out.println("-----------------------------------\n");
    }

    public int getOcupadas() { return ocupadas; }
    public int getCapacidade() { return vagas.length; }
}
