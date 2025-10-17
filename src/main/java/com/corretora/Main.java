package com.corretora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CorretoraLogica corretora = new CorretoraLogica();
        int opcao;

        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine();
            rotearOpcao(opcao, scanner, corretora);
        } while (opcao != 0);

        System.out.println("Saindo do sistema...");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- Menu Corretora Imobiliária ---");
        System.out.println("1. Cadastrar Casa");
        System.out.println("2. Cadastrar Apartamento");
        System.out.println("3. Listar todos os Imóveis");
        System.out.println("4. Alugar Imóvel");
        System.out.println("5. Devolver Imóvel");
        System.out.println("6. Calcular Valor do Aluguel");
        System.out.println("7. Listar Imóveis Alugados");
        System.out.println("8. Deletar Imóvel");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void rotearOpcao(int opcao, Scanner scanner, CorretoraLogica corretora) {
        switch (opcao) {
            case 1:
                corretora.cadastrarImovel(scanner, "casa");
                break;
            case 2:
                corretora.cadastrarImovel(scanner, "apartamento");
                break;
            case 3:
                corretora.listarTodosImoveis();
                break;
            case 4:
                corretora.alugarImovel(scanner);
                break;
            case 5:
                corretora.devolverImovel(scanner);
                break;
            case 6:
                corretora.calcularValorAluguel(scanner);
                break;
            case 7:
                corretora.listarImoveisAlugados();
                break;
            case 8:
                corretora.deletarImovel(scanner);
                break;
            case 0:
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}