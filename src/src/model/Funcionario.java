package model;

import java.util.ArrayList;

public class Funcionario extends Pessoa {
    private String matricula;
    private String cargo;

    public Funcionario(int codigo, String nome, String cpf, String matricula, String cargo) {
        super(codigo, nome, cpf);
        this.matricula = matricula;
        this.cargo = cargo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    private static ArrayList<Funcionario> funcionarios = new ArrayList<>();

    @Override
    //Função que cadastra um funcionario.
    public void cadastrar(Pessoa p) {
        // cria uma instancia de Funcionario chamada f, e converte a instancia p de Pessoa para Cliente com cast.
        Funcionario f = (Funcionario) p;
        // verifica se há ou não um cliente com esse cpf
        boolean cpfDuplicado = false;
        for (int i = 0; i < funcionarios.size(); i++) {
            if (f.getCpf().equalsIgnoreCase((funcionarios.get(i).getCpf()))) {
                cpfDuplicado = true;
                break;
            }
        }
        if (cpfDuplicado){
            System.out.println("Erro de cadastro: Esse CPF já foi cadastrado, tente novamente.");
        }else{
            funcionarios.add(f);
            System.out.println("Funcionário cadastrado com sucesso!");
        }
    }

    @Override
    public void remover(int codigo) {
    }

    @Override
    public Pessoa consultar(int codigo) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getCodigo() == (codigo)) {
                return funcionarios.get(i);
            }
        }
        return null;
    }

    private static final Funcionario auxiliar = new Funcionario(0, "", "", "", "");

    public static void listarTodos() {
        auxiliar.listar();
    }

    @Override
    public void listar() {
        for (int i = 0; i < funcionarios.size(); i++) {
            Funcionario f = funcionarios.get(i);
            System.out.println("------------------");
            System.out.println("Código: " + f.getCodigo());
            System.out.println("Nome: " + f.getNome());
            System.out.println("CPF: " + f.getCpf());
            System.out.println("Telefone: " + f.getMatricula());
            System.out.println("Email: " + f.getCargo());
            System.out.println("------------------");
        }
    }
}