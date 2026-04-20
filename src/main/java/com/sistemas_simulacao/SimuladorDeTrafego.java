package com.sistemas_simulacao;

public class SimuladorDeTrafego {

    private Veiculo[] pista;
    private int emPista;

    public SimuladorDeTrafego(int capacidade) {
        this.pista = new Veiculo[capacidade];
        this.emPista = 0;
    }

    public void adicionarVeiculo(Veiculo v) {
        if (emPista >= pista.length) {
            System.out.println("[ERRO] Pista cheia! Não é possível adicionar " + v.getMarca() + " " + v.getModelo() + ".");
            return;
        }
        pista[emPista++] = v;
        System.out.println(v + " adicionado à pista.");
    }

    public void simularAceleracao() {
        System.out.println("\n--- Simulando aceleração de todos os veículos ---");
        for (int i = 0; i < emPista; i++) {
            pista[i].acelerar();
            System.out.println("  " + pista[i]);
        }
    }

    public void simularInteracoes() {
        System.out.println("\n--- Simulando interações entre veículos ---");
        for (int i = 0; i < emPista; i++) {
            for (int j = i + 1; j < emPista; j++) {
                if (pista[j] instanceof Caminhao) {
                    pista[i].interagir((Caminhao) pista[j]);
                } else {
                    pista[i].interagir(pista[j]);
                }
            }
        }
    }

    public void exibirStatusPista() {
        System.out.println("\n=== Status da Pista (" + emPista + " veículos) ===");
        for (int i = 0; i < emPista; i++) {
            pista[i].exibirStatus();
        }
        System.out.println("=============================================\n");
    }

    public int getEmPista() { return emPista; }
    public int getCapacidade() { return pista.length; }
}
