package org.batistta;

import java.util.Scanner;

public class ExerciciosEstruturasControle {
    static Scanner scanner = new Scanner(System.in);


    public static void tabuada(){
        System.out.println("Insira um numero entre 1 e 10");
        int numero = scanner.nextInt();
        if( 10 < numero || numero < 0){
            System.out.println("Numero inserido invalido!");
            return;
        }
        for (int i = 1; i<=10; i++){
            System.out.printf(" %d x %d = %d \n", numero, i, (i*numero) );
        }
    }

    public static void calculadoraImc(){
        System.out.println("Insira seu peso>> ");
        double peso = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Insira sua altura>> ");
        double altura = scanner.nextDouble();
        scanner.nextLine();
        double imc = peso/(altura * altura);
        System.out.printf("Imc: %,.2f - ", imc);
        if(imc>=40){
            System.out.println("Obesidade III (Mórbida)");
        } else if (imc>=35) {
            System.out.println("Obesidade Grau II (Severa)");
        } else if (imc>=30){
            System.out.println("Obesidade Grau I");
        } else if (imc>=25) {
            System.out.println( "Levemente acima do peso");
        } else if (imc>=18.6) {
            System.out.println("Peso ideal");
        }else{
            System.out.println("Abaixo do peso");
        }
    }

    public static void listaDeParesOuImpares(){
        System.out.println("Insira um numero: ");
        int n1 = scanner.nextInt();
        int n2;
        do {
            System.out.println("Insira um numero maior que o primeiro: ");
            n2 = scanner.nextInt();
        } while (n2 < n1);
        System.out.println("Escolha entre impar (0) ou par (1)");
        int opt = scanner.nextInt();
        switch (opt){
            case 0 :
                for (int i = n2; i>=n1; i--){
                    if (i%2!=0){
                        System.out.printf("%d - ", i);
                    }
                }
                break;
            case 1:
                for (int i = n2; i>=n1; i--){
                    if (i%2==0){
                        System.out.printf("%d - ", i);
                    }
                }
                break;
            default:
                System.out.println("Opção invalida");
                break;
        }

    }

    public static void checagemNumeroMaior(){
        System.out.print("Insira um numero: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        int n2;
        do {
            System.out.printf("Insira um numero maior que o primeiro (%d): ", n);
            n2 = scanner.nextInt();
        } while (n / n2 != 0 || n>n2);


    }

}
