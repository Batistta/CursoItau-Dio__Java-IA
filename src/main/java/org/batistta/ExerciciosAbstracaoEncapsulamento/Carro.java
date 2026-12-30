package org.batistta.ExerciciosAbstracaoEncapsulamento;

import java.util.Arrays;

public class Carro {
    private String estado;
    private int velocidade;
    private int marcha;


    public Carro() {
        this.estado = "desligado";
        this.velocidade = 0;
        this.marcha = 0;
    }

    //funcionalidades
    public void ligar(){if((!this.estado.equals("ligado"))) this.estado = "ligado";}

    public void desligar(){if((!this.estado.equals("desligado")) && (this.velocidade == 0 && this.marcha == 0)) this.estado = "desligado";}

    public void acelerar(){
        if((((double)this.velocidade/(double)this.marcha)<20) && this.marcha!=0 && this.estado.equals("ligado")) {this.velocidade+=1;}
    }

    public void frear(){if(this.velocidade > 0 && this.estado.equals("ligado")) this.velocidade--;}

    public void trocarMarcha(int marcha) {
        if (Arrays.stream(new int[]{1, -1}).anyMatch((e) -> e == (this.marcha - marcha)) && this.estado.equals("ligado") && (0 <= marcha && marcha <= 6)) {
            if (this.marcha < marcha && this.velocidade == 20 * this.marcha) {
                this.marcha = marcha;
            } else if (this.marcha > marcha && this.velocidade == 20 * marcha + 1) {
                this.marcha = marcha;
            }
        }
    }

    public void virar(String lado){if( 1<= this.velocidade && this.velocidade <= 40 && this.estado.equals("ligado")){
        System.out.println("O carro virou para a(o) "+ lado);
    }}

    public void consultarEstado(){
        System.out.printf("Estado: %s \nVelocidade: %d\nMarcha: %d\n", this.estado, this.velocidade, this.marcha);
    }
}
