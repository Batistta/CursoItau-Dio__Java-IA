package org.batistta;

import java.util.*;
import java.util.stream.Collectors;

public class ExerciciosFundamentos {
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
    public static void diferencaIdade() {
        separador();
        System.out.println("Informe o nome e idade da primeira pessoa (nome-idade)");
        List<String> pessoa1 = Arrays.stream(input.nextLine().split("-")).toList();
        System.out.println("Informe o nome e idade da segunda pessoa (nome-idade)");
        List<String> pessoa2 = Arrays.stream(input.nextLine().split("-")).toList();
        List<Integer> idades = Arrays.asList(Integer.parseInt(pessoa1.get(1)), Integer.parseInt(pessoa2.get(1)));
        System.out.printf("A diferenca de idade entre %s (%s) e %s (%s) é de %d \n", pessoa1.get(0), pessoa1.get(1), pessoa2.get(0), pessoa2.get(1),
                idades.get(0).equals(idades.get(1)) ?
                        0:Math.max(idades.get(0), idades.get(1)) - Math.min(idades.get(0), idades.get(1))
        );
        separador();
    }
}
