package com.sistemas_simulacao;

public class Main {
    public static void main(String[] args) {

        // ============================================================
        // PARTE 1: O Primeiro Motor
        // ============================================================
        System.out.println("========== PARTE 1: O PRIMEIRO MOTOR ==========\n");

        Carro carro1 = new Carro("Toyota", "Corolla");
        Carro carro2 = new Carro("Honda", "Civic", 30.0);

        carro1.setPlaca("ABC-1234");
        carro2.setPlaca("XYZ-9999");

        System.out.println(carro1);
        System.out.println(carro2);

        // Testar aceleração sem combustível
        carro1.acelerar();

        // Abastecer e acelerar
        carro1.abastecer(40.0);
        carro1.acelerar();
        carro1.acelerar(25);
        System.out.println(carro1);

        // Frear
        carro1.frear();
        carro1.frear(15);
        System.out.println(carro1);

        // Garagem (Parte 1 — só carros)
        Garagem garagem = new Garagem(3);
        garagem.estacionar(carro1);
        garagem.estacionar(carro2);
        garagem.listarVeiculos();

        // ============================================================
        // PARTE 2: A Frota Diversificada
        // ============================================================
        System.out.println("========== PARTE 2: A FROTA DIVERSIFICADA ==========\n");

        Moto moto1 = new Moto("Yamaha", "MT-07", 600);
        Moto moto2 = new Moto("Honda", "CG 160");

        moto1.setPlaca("MOT-0001");
        moto2.setPlaca("MOT-0002");

        moto1.abastecer(15.0, "Gasolina");
        moto1.ligar();
        moto1.ligar("Esportivo");
        moto1.acelerar();
        moto1.acelerar();
        System.out.println(moto1);

        carro2.abastecer(50.0, "Etanol");
        carro2.ligar("Econômico");
        carro2.acelerar();
        System.out.println(carro2);

        // Garagem com Veiculo[] (carros e motos)
        garagem.estacionar(moto1);
        garagem.listarVeiculos();

        // Tentar ultrapassar capacidade
        garagem.estacionar(moto2);

        // Exibir status específico de cada tipo
        System.out.println("\n--- Status detalhado ---");
        carro1.exibirStatus();
        moto1.exibirStatus();

        // ============================================================
        // PARTE 3: O Simulador de Tráfego
        // ============================================================
        System.out.println("\n========== PARTE 3: O SIMULADOR DE TRÁFEGO ==========\n");

        Caminhao caminhao1 = new Caminhao("Volvo", "FH 460", 0, 25000);
        caminhao1.setPlaca("CAM-7777");
        caminhao1.abastecer(200.0, "Diesel");
        caminhao1.ligar();
        caminhao1.ligar("Econômico");

        SimuladorDeTrafego simulador = new SimuladorDeTrafego(5);
        simulador.adicionarVeiculo(carro1);
        simulador.adicionarVeiculo(moto1);
        simulador.adicionarVeiculo(caminhao1);

        // Abastecer carro1 para simular
        carro1.abastecer(30.0);

        simulador.exibirStatusPista();
        simulador.simularAceleracao();
        simulador.simularInteracoes();
        simulador.exibirStatusPista();

        // Testar equals por placa
        System.out.println("\n--- Comparação por placa (equals) ---");
        Carro carro3 = new Carro("Ford", "Ka");
        carro3.setPlaca("ABC-1234");
        System.out.println("carro1.equals(carro3) [mesma placa ABC-1234]: " + carro1.equals(carro3));
        System.out.println("carro1.equals(carro2) [placas diferentes]: " + carro1.equals(carro2));

        // Calcular consumo
        System.out.println("\n--- Consumo por veículo (km/L) ---");
        System.out.println("Carro:    " + carro1.calcularConsumo() + " km/L");
        System.out.println("Moto:     " + moto1.calcularConsumo() + " km/L");
        System.out.println("Caminhão: " + caminhao1.calcularConsumo() + " km/L");

        // Pista cheia
        System.out.println("\n--- Teste de pista cheia ---");
        simulador.adicionarVeiculo(carro2);
        simulador.adicionarVeiculo(moto2);
        simulador.adicionarVeiculo(new Carro("Fiat", "Uno")); // deve falhar
    }
}
