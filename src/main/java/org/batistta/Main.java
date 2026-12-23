package org.batistta;

import java.util.List;
import java.util.Scanner;


public class Main {
    /*
    1- Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem:
    "Olá 'Fulano' você tem 'X' anos".

    2- Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela
    (fórmula: área=lado X lado)

    3-Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela
    (fórmula: área=base X altura)

    4-Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
    */
    public static void exibirIdade(){
        System.out.print("Informe o seu nome e a sua idade (nome-idade)>> ");
        Scanner input = new Scanner(System.in);
        String entrada = input.nextLine();
        String[] split = entrada.split("-");
        System.out.printf("Olá %s, você tem %d anos de idade", split[0], Integer.valueOf(split[1]));
        input.close();
    }

    public static void main(String[] args) {
        exibirIdade();

        }
    }
