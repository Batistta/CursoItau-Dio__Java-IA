package org.batistta.ExerciciosAbstracaoEncapsulamento;

import java.math.BigDecimal;

public class ExerciciosAbstracaoEncapsulamento {
    public static void testeConta(){
        ContaBancaria conta = new ContaBancaria();
        conta.deposito(new BigDecimal("600"));
        conta.pagarBoleto(new BigDecimal("790"));
        conta.deposito(new BigDecimal("900.00"));
    }
    public static void testeCarro() {
        Carro carro = new Carro();
        carro.consultarEstado();
        carro.ligar();
        carro.trocarMarcha(1);
        for (int i = 0; i < 20; i++) {
            carro.acelerar();
        }
        carro.consultarEstado();
        carro.trocarMarcha(2);
        for (int i = 0; i < 20; i++) {
            carro.acelerar();
        }
        carro.consultarEstado();
        carro.frear();
        carro.virar("esquerda");
        carro.virar("direita");
        carro.consultarEstado();
        carro.desligar();
        carro.trocarMarcha(1);
        for (int i = 0; i < 20; i++) {
            carro.frear();
        }
        carro.trocarMarcha(0);
        carro.desligar();
        carro.consultarEstado();
    }
    public static void testeMaquina() {
        MaquinaDeBanho maquina = new MaquinaDeBanho();

        maquina.abastecerAgua();
        maquina.abastecerShampoo();

        maquina.adicionarAnimal();
        maquina.banho();
        maquina.removerAnimal();

        maquina.consultarRecursos();
        System.out.println("\nAnimal presente: " + maquina.verificarPresencaAnimal());

        maquina.limparMaquina();
        maquina.consultarRecursos();
    }
}
