package org.batistta.ExerciciosAbstracaoEncapsulamento;

import java.math.BigDecimal;

public class ExerciciosAbstracaoEncapsulamento {
    public static void testeConta(){
        ContaBancaria conta = new ContaBancaria();
        conta.deposito(new BigDecimal("600"));
        conta.pagarBoleto(new BigDecimal("790"));
        conta.deposito(new BigDecimal("900.00"));
    }
    public static void testeCarro(){

    }
}
