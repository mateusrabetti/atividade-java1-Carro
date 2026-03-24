package com.SGP.app;

import java.util.Scanner;

import com.SGP.modelos.Carro;
import com.SGP.utils.Validacoes;

public class validacoesmenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carro carro = new Carro("Teste", 20);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(carro.toString());
                    break;
                case 2:
                    alterarMarca(carro, scanner);
                    break;
                case 3:
                    alterarMoldelo(carro, scanner);
                    break;
                case 4:
                    carro.saudacao();
                    break;
                case 5:
                    alterarAno(carro, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados da carro");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar Ano");
        System.out.println("4. Mostrar saudação");
        System.out.println("5. Alterar Modelo");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarMarca(Carro carro, Scanner scanner) {
        System.out.print("Digite o novo marca: ");
        String novoMarca = scanner.nextLine();
        if (Validacoes.marcaValido(novoMarca)) {
            carro.setMarca(novoMarca);
            System.out.println("Marca alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErromarca(novoMarca));
        }
    }

    public static void alterarAno(Carro carro, Scanner scanner) {
        System.out.print("Digite a nova Ano: ");
        try {
            int novaAno = Integer.parseInt(scanner.nextLine());
            if (Validacoes.AnoValido(novaAno)) {
                carro.setAno(novaAno);
                System.out.println("Ano alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroAno(novoAno));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }

    public static void alterarModelo(Carro carro, Scanner scanner) {
        System.out.print("Digite a nova Modelo (em metros, ex: 1.75): ");
        try {
            double novaModelo = Double.parseDouble(scanner.nextLine());
            if (Validacoes.ModeloValido(novaModelo)) {
                carro.setModelo(novaModelo);
                System.out.println("Modelo alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroModelo(novoModelo));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número válido para a Modelo!");
        }
    }

}
