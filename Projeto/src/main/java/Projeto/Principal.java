package Projeto;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Digite o saldo inicial: ");
            double saldo = sc.nextDouble();

            System.out.print("Digite o limite de saque: ");
            double limite = sc.nextDouble();

            Conta conta = new Conta(saldo, limite);

            System.out.print("Digite o valor para saque: ");
            double valor = sc.nextDouble();

            conta.sacar(valor);

            System.out.println("Saque realizado com sucesso!");
            System.out.println("Novo saldo: " + conta.getSaldo());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

	}


