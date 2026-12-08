package view;
import model.*;
import controller.*;
import java.util.Scanner;

public class Main {
    // instancia da variavel de leitura
    Scanner scan = new Scanner(System.in);
    //criação das instancias de controllers
    private ClienteController clienteController = new ClienteController();
    private FuncionarioController funcionarioController = new FuncionarioController();
    private SolicitacaoController solicitacaoController = new SolicitacaoController();
    // funcionalidade de exibir menu
    public void exibirMenu() {
        // variavel que coleta a opção desejada do usuário
        int escolha = -1;
        // loop que percorre e coleta todo o fluxo de interação do usuário
        do {
            // print das opções do usuário e solicitação da opçao ao fim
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
            // recolhe a escolha
            escolha = scan.nextInt();
            scan.nextLine(); // limpar o buffer para evitar bug
            // estrutura de decisão baseado na escolha do usuário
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
                    // opção extra pro usuário conseguir encerrar o menu
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    // opção de exceção
                    System.out.println("Opcao invalida! Tente novamente.");
                    break;
            }
        } while (escolha != 0); // condição de parada do do-while
    }
    // Ariel implementou
    public void Registrar(int escolha) {
        // entrada de dados
        System.out.print("Codigo: ");
        int codigo = scan.nextInt();
        scan.nextLine();
        System.out.print("Nome: ");
        String nome = scan.nextLine();
        System.out.print("CPF: ");
        String cpf = scan.nextLine();

        if (escolha == 1) {
            // fluxo de escolha do Cliente
            System.out.print("Telefone: ");
            String telefone = scan.nextLine();
            System.out.print("Email: ");
            String email = scan.nextLine();
            Cliente C = new Cliente(codigo, nome, cpf, telefone, email);
            // validação implementada por Ariel
            if (clienteController.existeCpf(C.getCpf()) || funcionarioController.existeCpf(C.getCpf())) {
                System.out.println("Erro! Este CPF já foi registrado!");
            } else {
                clienteController.cadastrar(C); // Agora chama o CONTROLLER
            }

        } else if (escolha == 2) {
            // fluxo de escolha do Cliente
            System.out.print("Matricula: ");
            String matricula = scan.nextLine();
            System.out.print("Cargo: ");
            String cargo = scan.nextLine();
            Funcionario F = new Funcionario(codigo, nome, cpf, matricula, cargo);
            // validação implementada por Ariel
            if (clienteController.existeCpf(F.getCpf()) || funcionarioController.existeCpf(F.getCpf())) {
                System.out.println("Erro! Este CPF já foi registrado!");
            } else {
                funcionarioController.cadastrar(F);
            }
        }
    }
    // Camille implementou
    public void registrarSolicitacao() {
        System.out.println("----- NOVA SOLICITACAO -----");
        System.out.print("Digite o codigo do cliente: ");
        int codigoCliente = scan.nextInt();
        scan.nextLine();

        Cliente cliente = clienteController.consultar(codigoCliente);
        // validação implementada por Camille
        if (cliente == null) {
            System.out.println("Erro: Cliente nao encontrado. Cadastre-o primeiro.");
            return;
        }
        // recebe os dados dos usuários
        System.out.print("Descricao do problema: ");
        String descricao = scan.nextLine();
        System.out.print("Tipo de atendimento: ");
        String tipo = scan.nextLine();

        Solicitacao s = new Solicitacao(cliente, descricao, tipo);
        // puxa cadastrar do controller
        solicitacaoController.cadastrar(s);
    }
    // funcionalidade de realizar atendimento implementada por Camille
    public void realizarAtendimento() {
        System.out.println("----- ATENDIMENTO -----");
        System.out.println("1. Iniciar proximo da fila");
        System.out.println("2. Finalizar atendimento atual");
        System.out.print("Escolha: ");
        int opcao = scan.nextInt();
        scan.nextLine();
        // recebe os dados da solicitação
        if (opcao == 1) {
            System.out.print("Digite o codigo do funcionario: ");
            int codigoFuncionario = scan.nextInt();
            scan.nextLine();

            Funcionario f = funcionarioController.consultar(codigoFuncionario);
            // validação de usuário naoo encontrado pelo codigo
            if (f == null) {
                System.out.println("Erro: Funcionario nao encontrado.");
                return;
            }
            // aplicando tratamento de exceções
            try {
                // inicia o atendimento caso a opcao seja 1
                solicitacaoController.iniciarAtendimento(f);
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } else if (opcao == 2) {
            try {
                // finaliza o atendimento caso a opcao seja 2
                solicitacaoController.finalizarAtendimento();
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } else {
            System.out.println("Opcao invalida.");
        }
    }
    // Camille implementou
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
    // método main e somente o que ele faz é instanciar um filho Main e chamar exibirMenu()
    public static void main(String[] args) {
        Main executando = new Main();
        executando.exibirMenu();
    }
}