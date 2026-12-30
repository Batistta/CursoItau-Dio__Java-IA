package org.batistta.ExerciciosAbstracaoEncapsulamento;

import java.math.BigDecimal;

public class ContaBancaria {
    private BigDecimal saldo;
    private BigDecimal limiteCheque;
    private BigDecimal valorUtilizadoCheque;

    public ContaBancaria() {
        this.valorUtilizadoCheque = BigDecimal.ZERO;
    }

    public BigDecimal getSaldo(){
        return this.saldo;
    }

    public void deposito(BigDecimal valorDeposito){
        // Primeiro Deposito
        if (this.saldo == null) {
            // Ate 500,00, recebe cheque especial de 50
            if (valorDeposito.compareTo(new BigDecimal("500")) <= 0){
                this.limiteCheque = new BigDecimal("50.00");
            }
            // Acima de 500,00, recebe um cheque de 50% do valor do primeiro deposito
            else if (valorDeposito.compareTo(new BigDecimal("500")) > 0){
                this.limiteCheque = valorDeposito.multiply(new BigDecimal("0.5"));
            }
        }
        this.saldo = BigDecimal.ZERO;
        this.saldo = this.saldo.add(valorDeposito);

        // Caso tenha valores pendentes
        if (this.valorUtilizadoCheque.compareTo(BigDecimal.ZERO) > 0){
            if (this.saldo.compareTo(this.valorUtilizadoCheque) > 0){
                BigDecimal desconto = this.saldo.min(this.valorUtilizadoCheque);
                this.saldo = this.saldo.subtract(desconto);
                this.valorUtilizadoCheque = this.valorUtilizadoCheque.subtract(desconto);
            }
        }
    }

    public BigDecimal[] usoCheque(){
            return new BigDecimal[]{this.limiteCheque, this.valorUtilizadoCheque};
    }

    public void pagarBoleto(BigDecimal valor) {
        if(this.saldo.add(this.limiteCheque.subtract(this.valorUtilizadoCheque)).compareTo(valor) <= 0){
            return;
        }
        BigDecimal descontoSaldo = this.saldo.min(valor);
        this.saldo = this.saldo.subtract(descontoSaldo);
        valor = valor.subtract(descontoSaldo);
        if (valor.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal chequeDisponivel =
                    this.limiteCheque.subtract(this.valorUtilizadoCheque);
            BigDecimal descontoCheque = valor.min(chequeDisponivel);
            this.valorUtilizadoCheque =
                    this.valorUtilizadoCheque.add(descontoCheque);
        }
    }

}
