package view;
import model.Cliente;
import model.Funcionario;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    ArrayList<Cliente> clientes = new ArrayList<>();
    ArrayList<Funcionario> funcionarios = new ArrayList<>();
    // instancia variavel de leitura
    Scanner scan = new Scanner(System.in);

    public  void exibirMenu(){
        //Variável escolha usada nas escolhas do usuário em estruturas para decidir oque será feito ou não
        int escolha;
        // Função que imprime o menu de opções
        System.out.println("------ MENU ------");
        System.out.println("0. Encerrar");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Cadastrar Funcionario");
        //Coloquei apenas as opções que já estão disponíveis
        System.out.println("------------------");
        System.out.println("Digite o número da opção: ");
        do {
            escolha = scan.nextInt(); //Escaneia a opção escolhida peelo usuário
            scan.nextLine(); // linha para limpar o buffer e evitar bug
            switch (escolha) {
                case 1:
                    System.out.println("----- CLIENTE -----");
                    Registrar(escolha);
                    System.out.println("------------------");
                    break;
                case 2:
                    System.out.println("----- FUNCIONARIO -----");
                    Registrar(escolha);
                    System.out.println("------------------");
                    break;
                case 3:
                    System.out.println("---------------------------");
                    System.out.println("1. Para listar clientes.");
                    System.out.println("2. Para listar funcionarios.");
                    System.out.println("---------------------------");
                    escolha = scan.nextInt();
                    if (escolha == 1) {
                        Cliente.listarTodos();
                    }  else if (escolha == 2) {
                        Funcionario.listarTodos();
                    }
            }
        } while (escolha != 0); //Finaliza as entradas uma vez que o usuário digita 0
    }
    // Função que registra um Cliente OU Funcionário
    public void Registrar(int escolha) {
        //Estrutura que decide se será inserido Cliente OU Funcionário
        System.out.print("Codigo: ");
        int codigo = scan.nextInt();
        scan.nextLine();
        System.out.print("Nome: ");
        String nome = scan.nextLine();
        System.out.print("CPF: ");
        String cpf = scan.nextLine();
        if (escolha == 1) {
            System.out.print("Telefone: ");
            String telefone = scan.nextLine();
            System.out.print("Email:");
            String email = scan.nextLine();
            Cliente C = new Cliente(codigo, nome, cpf, telefone, email);
            C.cadastrar(C);

        } else if (escolha == 2) {
            System.out.print("Matricula: ");
            String matricula = scan.nextLine();
            System.out.print("Cargo: ");
            String cargo = scan.nextLine();
            Funcionario F = new Funcionario(codigo, nome, cpf, matricula, cargo);
            F.cadastrar(F);
        }
    }
    public static void main(String[] args) {
        Main executando = new Main();
        executando.exibirMenu();
    }
}
