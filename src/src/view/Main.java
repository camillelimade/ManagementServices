package view;

import model.*;
import controller.*;
import java.util.Scanner;

public class Main {
    Scanner scan = new Scanner(System.in);

    private ClienteController clienteController = new ClienteController();
    private FuncionarioController funcionarioController = new FuncionarioController();
    private SolicitacaoController solicitacaoController = new SolicitacaoController();

    public void exibirMenu() {
        int escolha = -1;

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("0. Encerrar");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Funcionario");
            System.out.println("3. Registrar Solicitacao de Atendimento");
            System.out.println("4. Realizar Proximo Atendimento");
            System.out.println("5. Consultar Historico de Atendimentos");
            System.out.println("6. Desfazer Ultima Operacao");
            System.out.println("7. Consultar Fila de Atendimento");
            System.out.println("8. Listar Clientes");
            System.out.println("9. Listar Funcionarios");
            System.out.println("------------------");
            System.out.print("Digite o numero da opcao: ");

            escolha = scan.nextInt();
            scan.nextLine(); // limpar o buffer

            switch (escolha) {
                case 1:
                    System.out.println("----- CLIENTE -----");
                    Registrar(escolha);
                    break;
                case 2:
                    System.out.println("----- FUNCIONARIO -----");
                    Registrar(escolha);
                    break;
                case 3:
                    registrarSolicitacao();
                    break;
                case 4:
                    realizarAtendimento();
                    break;
                case 5:
                    solicitacaoController.listarHistorico();
                    break;
                case 6:
                    desfazerOperacao();
                    break;
                case 7:
                    solicitacaoController.listar();
                    break;
                case 8:
                    clienteController.listar();
                    break;
                case 9:
                    funcionarioController.listar();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida! Tente novamente.");
                    break;
            }
        } while (escolha != 0);
    }

    public void Registrar(int escolha) {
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
            System.out.print("Email: ");
            String email = scan.nextLine();
            Cliente C = new Cliente(codigo, nome, cpf, telefone, email);

            if (clienteController.existeCpf(C.getCpf()) || funcionarioController.existeCpf(C.getCpf())) {
                System.out.println("Erro! Este CPF já foi registrado!");
            } else {
                clienteController.cadastrar(C); // Agora chama o CONTROLLER
            }

        } else if (escolha == 2) {
            System.out.print("Matricula: ");
            String matricula = scan.nextLine();
            System.out.print("Cargo: ");
            String cargo = scan.nextLine();
            Funcionario F = new Funcionario(codigo, nome, cpf, matricula, cargo);

            if (clienteController.existeCpf(F.getCpf()) || funcionarioController.existeCpf(F.getCpf())) {
                System.out.println("Erro! Este CPF já foi registrado!");
            } else {
                funcionarioController.cadastrar(F);
            }
        }
    }

    public void registrarSolicitacao() {
        System.out.println("----- NOVA SOLICITACAO -----");
        System.out.print("Digite o codigo do cliente: ");
        int codigoCliente = scan.nextInt();
        scan.nextLine();

        Cliente cliente = clienteController.consultar(codigoCliente);
        if (cliente == null) {
            System.out.println("Erro: Cliente nao encontrado. Cadastre-o primeiro.");
            return;
        }

        System.out.print("Descricao do problema: ");
        String descricao = scan.nextLine();
        System.out.print("Tipo de atendimento: ");
        String tipo = scan.nextLine();

        Solicitacao s = new Solicitacao(cliente, descricao, tipo);
        solicitacaoController.cadastrar(s);
    }

    public void realizarAtendimento() {
        System.out.println("----- ATENDIMENTO -----");
        System.out.println("1. Iniciar proximo da fila");
        System.out.println("2. Finalizar atendimento atual");
        System.out.print("Escolha: ");
        int opcao = scan.nextInt();
        scan.nextLine();

        if (opcao == 1) {
            System.out.print("Digite o codigo do funcionario: ");
            int codigoFuncionario = scan.nextInt();
            scan.nextLine();

            Funcionario f = funcionarioController.consultar(codigoFuncionario);
            if (f == null) {
                System.out.println("Erro: Funcionario nao encontrado.");
                return;
            }

            try {
                solicitacaoController.iniciarAtendimento(f);
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } else if (opcao == 2) {
            try {
                solicitacaoController.finalizarAtendimento();
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } else {
            System.out.println("Opcao invalida.");
        }
    }

    public void desfazerOperacao() {
        System.out.print("Tem certeza que deseja desfazer a ultima operacao? (S/N): ");
        String resposta = scan.nextLine();
        if (resposta.equalsIgnoreCase("S")) {
            try {
                solicitacaoController.desfazerUltimaOperacao();
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Main executando = new Main();
        executando.exibirMenu();
    }
}