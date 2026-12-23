package org.batistta;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Exercicios {
    static Scanner input = new Scanner(System.in);

    public static void separador(){
        System.out.println("");
        System.out.println("=".repeat(15));
        System.out.println("");
    }

    /* 1- Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem:
    "Olá 'Fulano' você tem 'X' anos".*/

    public static void ExibirIdade(){
        separador();
        System.out.print("Informe o seu nome e a sua idade (nome-idade)>> ");
        String entrada = input.nextLine();
        String[] split = entrada.split("-");
        System.out.printf("Olá %s, você tem %d anos de idade", split[0], Integer.valueOf(split[1]));
        input.nextLine();
        separador();
    }

    /*2- Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela
      (fórmula: área=lado X lado)*/
    public static void areaQuadrado(){
        separador();
        System.out.print("Informe o tamanho da lateral do quadrado>>");
        int lado = input.nextInt();
        System.out.println("Area = " + (Math.pow(lado, 2)));
        input.nextLine();
        separador();
    }

    /*3-Escreva um código que receba a base e a altura de um retângulo, calcule sua área e exiba na tela
      (fórmula: área=base X altura)*/
    public static void areaRetangulo(){
        separador();
        System.out.print("Informe o tamanho da lateral do retângulo ({comprimento}X{largura})>>");
        List<Integer> lista =
                        Arrays.stream(
                                input.nextLine()
                                        .toUpperCase()
                                        .split("X"))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        System.out.println("Area do retangulo: "+ (lista.get(0) * lista.get(1)));
        input.nextLine();
        separador();
    }

    /*4-Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas*/
}
