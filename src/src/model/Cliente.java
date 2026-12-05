package model;

import java.util.ArrayList;

public class Cliente extends Pessoa {
    private String telefone;
    private String email;

    public Cliente(int codigo, String nome, String cpf, String telefone, String email) {
        super(codigo, nome, cpf);
        this.telefone = telefone;
        this.email = email;
    }

    public Cliente() {}

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private static ArrayList<Cliente> clientes = new ArrayList<>();

    @Override
    //Função que cadastra um cliente.
    public void cadastrar(Pessoa p) {
        // cria uma instancia de Cliente chamada c, e converte a instancia p de Pessoa para Cliente com cast.
        Cliente c = (Cliente) p;
        // verifica se há ou não um cliente com esse cpf
        boolean cpfDuplicado = false;
        for (int i = 0; i < clientes.size(); i++) {
            if (c.getCpf().equalsIgnoreCase((clientes.get(i).getCpf()))) {
                cpfDuplicado = true;
                break;
            }
        }
        if (cpfDuplicado){
            System.out.println("Erro de cadastro: Esse CPF já foi cadastrado, tente novamente.");
        }else {
            // por fim c já está pronta para ser adicionada como Cliente no array, e é isso que ocorre.
            clientes.add(c);
            // por ser uma função void o sistema já verifica e retorna a conclusão de sucesso.
            System.out.println("Cliente cadastrado com sucesso!");
        }
    }

    @Override
    public void remover(int codigo){}

    @Override
    public Cliente consultar(int codigo) {
        for (int i = 0; i<clientes.size();i++){
            if(clientes.get(i).getCodigo() == (codigo)){
                return clientes.get(i);
            }
        }
        return null;
    }

    private static final Cliente auxiliar = new Cliente(0, "", "", "", "");

    public static void listarTodos() {
        auxiliar.listar();
    }



    @Override
    public void listar() {
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            System.out.println("------------------");
            System.out.println("Código: " + c.getCodigo());
            System.out.println("Nome: " + c.getNome());
            System.out.println("CPF: " + c.getCpf());
            System.out.println("Telefone: " + c.getTelefone());
            System.out.println("Email: " + c.getEmail());
            System.out.println("------------------");
        }
    }

    static void main(String[] args) {
        Cliente executar = new Cliente();
        executar.listar();
    }
}
