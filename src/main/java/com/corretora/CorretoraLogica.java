package com.corretora;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CorretoraLogica {

    private List<Imovel> imoveis = new ArrayList<>();

    public void cadastrarImovel(Scanner scanner, String tipo) {
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Número: ");
        int numero = scanner.nextInt();
        System.out.print("Valor do aluguel mensal: ");
        double valorAluguel = scanner.nextDouble();
        scanner.nextLine();

        Proprietario prop = cadastrarProprietario(scanner);

        if ("casa".equals(tipo)) {
            imoveis.add(new Casa(endereco, numero, valorAluguel, prop));
            System.out.println("Casa cadastrada com sucesso!");
        } else {
            imoveis.add(new Apartamento(endereco, numero, valorAluguel, prop));
            System.out.println("Apartamento cadastrado com sucesso!");
        }
    }

    private Proprietario cadastrarProprietario(Scanner scanner) {
        System.out.println("\n--- Dados do Proprietário ---");
        System.out.print("Nome: ");
        String nomeProp = scanner.nextLine();
        System.out.print("CPF: ");
        String cpfProp = scanner.nextLine();
        System.out.print("Telefone: ");
        String telProp = scanner.nextLine();
        return new Proprietario(nomeProp, cpfProp, telProp);
    }
    
    public void listarTodosImoveis() {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
            return;
        }
        System.out.println("\n--- Lista de Todos os Imóveis ---");
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel imovel = imoveis.get(i);
            System.out.println("ID: " + i);
            System.out.println("  Endereço: " + imovel.getEndereco() + ", " + imovel.getNumero());
            System.out.printf("  Valor Mensal: R$ %.2f\n", imovel.getValorAluguelMensal());
            System.out.println("  Status: " + imovel.estaAlugado());
            if (imovel.isAlugado() && imovel.getInquilino() != null) {
                System.out.println("  Inquilino: " + imovel.getInquilino().getNome());
            }
            System.out.println("-------------------------");
        }
    }

    public void alugarImovel(Scanner scanner) {
        System.out.println("\n--- Imóveis Disponíveis para Alugar ---");
        List<Imovel> disponiveis = new ArrayList<>();
        for (int i = 0; i < imoveis.size(); i++) {
            if (!imoveis.get(i).isAlugado()) {
                disponiveis.add(imoveis.get(i));
                System.out.println("ID: " + i + " | " + imoveis.get(i).estaAlugado());
            }
        }

        if (disponiveis.isEmpty()) {
            System.out.println("Não há imóveis disponíveis para alugar no momento.");
            return;
        }

        System.out.print("\nDigite o ID do imóvel que deseja alugar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id >= 0 && id < imoveis.size() && !imoveis.get(id).isAlugado()) {
            Imovel imovel = imoveis.get(id);
            System.out.println("\n--- Cadastro do Inquilino ---");
            System.out.print("Nome do inquilino: ");
            String nome = scanner.nextLine();
            System.out.print("CPF do inquilino: ");
            String cpf = scanner.nextLine();
            System.out.print("Telefone do inquilino: ");
            String telefone = scanner.nextLine();

            Inquilino novoInquilino = new Inquilino(nome, cpf, telefone);
            imovel.setInquilino(novoInquilino);
            imovel.setAlugado(true);
            System.out.println("Imóvel alugado para " + nome + " com sucesso!");
        } else {
            System.out.println("ID inválido ou imóvel não está disponível.");
        }
    }

    public void devolverImovel(Scanner scanner) {
        System.out.println("\n--- Imóveis Atualmente Alugados ---");
        List<Imovel> alugados = new ArrayList<>();
        for (int i = 0; i < imoveis.size(); i++) {
            if (imoveis.get(i).isAlugado()) {
                alugados.add(imoveis.get(i));
                System.out.println("ID: " + i + " | Endereço: " + imoveis.get(i).getEndereco() + ", " + imoveis.get(i).getNumero() + " | Inquilino: " + imoveis.get(i).getInquilino().getNome());
            }
        }

        if (alugados.isEmpty()) {
            System.out.println("Não há imóveis alugados para devolver.");
            return;
        }

        System.out.print("\nDigite o ID do imóvel que será devolvido: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id >= 0 && id < imoveis.size() && imoveis.get(id).isAlugado()) {
            Imovel imovel = imoveis.get(id);
            imovel.setAlugado(false);
            imovel.setInquilino(null);
            System.out.println("Imóvel devolvido com sucesso e agora está disponível.");
        } else {
            System.out.println("ID inválido ou imóvel não estava alugado.");
        }
    }

    public void calcularValorAluguel(Scanner scanner) {
        listarTodosImoveis();
        if (imoveis.isEmpty()) return;

        System.out.print("Digite o ID do imóvel para calcular o aluguel: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id < 0 || id >= imoveis.size()) {
            System.out.println("ID inválido!");
            return;
        }

        Imovel imovel = imoveis.get(id);

        System.out.print("\nDeseja simular um contrato de longa data com desconto? (s/n): ");
        String opcaoDesconto = scanner.nextLine();
        
        boolean comDesconto = opcaoDesconto.equalsIgnoreCase("s");

        if (comDesconto) {
            System.out.println("\nFaixas de Desconto:");
            System.out.println(" - 12 a 23 meses: 5% de desconto");
            System.out.println(" - 24 a 35 meses: 10% de desconto");
            System.out.println(" - 36 meses ou mais: 15% de desconto");
        }

        System.out.print("\nDigite a quantidade de meses do contrato: ");
        int meses = scanner.nextInt();
        scanner.nextLine();

        double valorBase = imovel.getValorAluguelMensal();
        double valorTotal = valorBase * meses;

        System.out.println("\n--- Cálculo do Aluguel ---");
        System.out.printf("Valor Mensal: R$ %.2f\n", valorBase);
        System.out.printf("Período: %d meses\n", meses);
        System.out.printf("Valor Total (sem desconto): R$ %.2f\n", valorTotal);

        if (comDesconto) {
            double desconto = 0.0;
            String motivoDesconto = "";

            if (meses >= 36) {
                desconto = valorTotal * 0.15;
                motivoDesconto = "(15%)";
            } else if (meses >= 24) {
                desconto = valorTotal * 0.10;
                motivoDesconto = "(10%)";
            } else if (meses >= 12) {
                desconto = valorTotal * 0.05;
                motivoDesconto = "(5%)";
            }
            
            if (desconto > 0) {
                System.out.printf("Desconto de Longa Data: -R$ %.2f %s\n", desconto, motivoDesconto);
            } else {
                System.out.println("Desconto: R$ 0,00 (Período inferior a 12 meses)");
            }
        }
        
        double valorFinal = valorTotal;
        if (comDesconto) {
            if (meses >= 36) valorFinal -= valorTotal * 0.15;
            else if (meses >= 24) valorFinal -= valorTotal * 0.10;
            else if (meses >= 12) valorFinal -= valorTotal * 0.05;
        }

        System.out.printf("VALOR FINAL A PAGAR: R$ %.2f\n", valorFinal);
    }
    
    public void listarImoveisAlugados() {
        List<Imovel> alugados = imoveis.stream()
                                      .filter(Imovel::isAlugado)
                                      .collect(Collectors.toList());

        if (alugados.isEmpty()) {
            System.out.println("\nNenhum imóvel alugado no momento.");
            return;
        }

        System.out.println("\n--- Lista de Imóveis Alugados ---");
        for (Imovel imovel : alugados) {
            System.out.println("-------------------------");
            System.out.println("Endereço: " + imovel.getEndereco() + ", " + imovel.getNumero());
            System.out.printf("Valor Mensal: R$ %.2f\n", imovel.getValorAluguelMensal());
            if (imovel.getInquilino() != null) {
                System.out.println("Inquilino: " + imovel.getInquilino().getNome() + 
                                   " | Contato: " + imovel.getInquilino().getTelefone());
            }
        }
        System.out.println("-------------------------");
    }
    
    public void deletarImovel(Scanner scanner) {
        listarTodosImoveis();
        if (imoveis.isEmpty()) return;

        System.out.print("Digite o ID do imóvel que deseja deletar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id >= 0 && id < imoveis.size()) {
            imoveis.remove(id);
            System.out.println("Imóvel deletado com sucesso!");
        } else {
            System.out.println("ID inválido!");
        }
    }
}