package model;

import java.util.ArrayList;
import  java.util.Scanner;

public class Main {
    static int escolha; //Variável escolha usada nas escolhas do usuário em estruturas para decidir oque será feito ou não
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Funcionario> funcionarios = new ArrayList<>();

    static Scanner scan = new Scanner(System.in);
    static void Menu(){ //Função que imprime o menu de opções
        System.out.println("------ MENU ------");
        System.out.println("0. Encerrar");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Cadastrar Funcionario");
        //Coloquei apenas as opções que já estão disponíveis
        System.out.println("------------------");
        System.out.println("Digite o número da opção: ");
    }

    static void Inserir() { // Função que registra um Cliente OU Funcionário
        System.out.print("Codigo: ");
        String codigo = scan.nextLine();
        System.out.print("Nome: ");
        String nome = scan.nextLine();
        System.out.print("CPF: ");
        String cpf = scan.nextLine();

        //Estrutura que decide se será inserido Cliente OU Funcionário
        if (escolha == 1) {
            System.out.print("Telefone: ");
            String telefone = scan.nextLine();
            System.out.print("Email:");
            String email= scan.nextLine();
            clientes.add(new Cliente(codigo, nome, cpf, telefone, email));
        } else if (escolha == 2) {
            System.out.print("Matricula: ");
            String matricula = scan.nextLine();
            System.out.print("Cargo: ");
            String cargo = scan.nextLine();
            funcionarios.add(new Funcionario(codigo, nome, cpf, matricula, cargo));
        }
    }

    public static void main(String[] args) {
        do {
            Menu(); //Imprime o menu
            escolha = scan.nextInt(); //Escaneia a opção escolhida peelo usuário
            scan.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println("----- CLIENTE -----");
                    Inserir();
                    System.out.println("------------------");
                    break;
                case 2:
                    System.out.println("----- FUNCIONARIO -----");
                    Inserir();
                    System.out.println("------------------");
                    break;
            }
        } while (escolha != 0); //Finaliza as entradas uma vez que o usuário digita 0
    }
}
