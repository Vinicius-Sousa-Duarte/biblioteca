package com.umc.biblioteca.view;

import com.umc.biblioteca.controller.BibliotecaController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 9) {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ESCOLAR ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Livro");
            System.out.println("3. Realizar Empréstimo");
            System.out.println("4. Realizar Devolução");
            System.out.println("5. Relatório de Atrasados");
            System.out.println("9. Sair");
            System.out.print("Escolha: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                scanner.next(); 
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("--- Cadastro de Aluno ---");
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String mat = scanner.nextLine();
                    System.out.print("Turma: ");
                    String turma = scanner.nextLine();
                    controller.cadastrarAluno(nome, mat, turma);
                    break;
                case 2:
                    System.out.println("--- Cadastro de Livro ---");
                    System.out.print("Titulo: ");
                    String tit = scanner.nextLine();
                    System.out.print("Autor: ");
                    String aut = scanner.nextLine();
                    System.out.print("Ano: ");
                    int ano = scanner.nextInt();
                    System.out.print("Quantidade: ");
                    int qtd = scanner.nextInt();
                    controller.cadastrarLivro(tit, aut, ano, qtd);
                    break;
                case 3:
                    System.out.print("ID Aluno: ");
                    int idA = scanner.nextInt();
                    System.out.print("ID Livro: ");
                    int idL = scanner.nextInt();
                    System.out.println(controller.realizarEmprestimo(idA, idL));
                    break;
                case 4:
                    System.out.print("ID Empréstimo: ");
                    int idE = scanner.nextInt();
                    System.out.print("ID Livro devolvido: ");
                    int idLDev = scanner.nextInt();
                    controller.realizarDevolucao(idE, idLDev);
                    System.out.println("Devolvido!");
                    break;
                case 5:
                    controller.imprimirRelatorioAtrasados();
                    break;
            }
        }
        scanner.close();
    }
}