package org.batistta;

import java.util.Scanner;

public class ExerciciosEstruturasControle {
    static Scanner scanner = new Scanner(System.in);

    /*1. Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;*/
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

    /*2. Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC
    (IMC = peso/(altura * altura))
    e seja exibida a mensagem de acordo com o resultado:
       - Se for menor ou igual a 18,5 "Abaixo do peso";
       - se for entre 18,6 e 24,9 "Peso ideal";
       - Se for entre 25,0 e 29,9 "Levemente acima do peso";
       - Se for entre 30,0 e 34,9 "Obesidade Grau I";
       - Se for entre 35,0 e 39,9 "Obesidade Grau II (Severa)";
       - Se for maior ou igual a 40,0 "Obesidade III (Mórbida)";*/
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

    /*3. Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe
    entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a
    seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente; */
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

    /*4. Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a
    execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de
    0 na divisão, números menores que o primeiro número devem ser ignorados */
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
