package com.simulador;

import com.simulador.controller.ContaController;

import java.util.Scanner;

public class Banco {
    public static void main(String[] args) {
        ContaController contaControllers = new ContaController();

        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("MENU");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar");
            System.out.println("0 - Sair");

            System.out.println("Escolha uma Opção");
            int escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha){
                case 1 ->{
                    System.out.println("Voce escolheu fazer um deposito");

                    System.out.println("Quanto deseja depoistar");
                    double deposito = scanner.nextDouble();
//                    scanner.nextLine();

                    contaControllers.depositar(deposito);

                }

                case 2 -> {
                    System.out.println("Voce escolheu fazer um Saque");

                    System.out.println("Quanto deseja sacar?");
                    double saque = scanner.nextDouble();
//                    scanner.nextLine();

                    contaControllers.sacar(saque);

                }

                case 3 -> {
                    System.out.println("Voce escolheu fazer uma Consulta");
                    System.out.println(contaControllers.consultar());
                }

                case 0 -> {
                    System.out.println("Encerrando");
                    return;
                }

                default -> System.out.println("Opcao invalida");
            }

        }

    }

}
