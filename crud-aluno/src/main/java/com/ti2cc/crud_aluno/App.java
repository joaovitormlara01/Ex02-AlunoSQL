package com.ti2cc.crud_aluno;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlunoDAO dao = new AlunoDAO();

        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\nMENU");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("5 - Sair");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();

                    Aluno a = new Aluno(0, nome, idade);

                    dao.inserir(a);

                    break;

                case 2:

                    List<Aluno> alunos = dao.listar();

                    for (Aluno aluno : alunos) {
                        System.out.println(aluno);
                    }

                    break;

                case 3:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Novo nome: ");
                    String nomeNovo = sc.nextLine();

                    System.out.print("Nova idade: ");
                    int idadeNova = sc.nextInt();

                    Aluno atualizado = new Aluno(id, nomeNovo, idadeNova);

                    dao.atualizar(atualizado);

                    break;

                case 4:

                    System.out.print("ID para excluir: ");
                    int idExcluir = sc.nextInt();

                    dao.excluir(idExcluir);

                    break;

                case 5:

                    System.out.println("Encerrando...");

                    break;
            }
        }

        sc.close();
    }
}