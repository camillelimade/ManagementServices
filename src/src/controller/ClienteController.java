package controller;
import model.Cliente;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class ClienteController implements Gerenciavel<Cliente> {
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    @Override
    public void cadastrar(Cliente clienteNovo) {
        boolean cpfDuplicado = false;
        for (Cliente c : clientes) {
            if (c.getCpf().equalsIgnoreCase((clienteNovo.getCpf()))) {
                System.out.println("Erro de cadastro: Esse CPF já foi cadastrado, tente novamente.");
                return;
            }
        }
        clientes.add(clienteNovo);
        System.out.println("Cliente cadastrado com sucesso!");
    }
    @Override
    public void remover(int codigo) {
        if (clientes.isEmpty()){
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return;
        }
        for (Cliente c: clientes){
            if (c.getCodigo() == codigo){
                clientes.remove(c);
                System.out.printf("Cliente do código " + codigo + ", removido com sucesso!");
            }
        }
        System.out.printf("Cliente não encontrado, verifique a listagem e tente novamente");
    }
    @Override
    public Cliente consultar(int codigo) {
        if (clientes.isEmpty()){
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return null;
        }
        for (Cliente c: clientes){
            if(c.getCodigo() == (codigo)){
                return c;
            }
        }
        System.out.println("Não há registro do cliente registrado no sistema, confira a listagem e tente novamente.");
        return null;
    }
    @Override
    public void listar() {
        if (clientes.isEmpty()){
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return;
        }
        for (Cliente c: clientes) {
            System.out.println("------------------");
            System.out.println("Código: " + c.getCodigo());
            System.out.println("Nome: " + c.getNome());
            System.out.println("CPF: " + c.getCpf());
            System.out.println("Telefone: " + c.getTelefone());
            System.out.println("Email: " + c.getEmail());
            System.out.println("------------------");
        }
    }
    public boolean existeCliente(int codigo){
        if (consultar(codigo) == null){
            System.out.printf("Cliente com código " + codigo + ", não encontrado");
        }else {
            consultar(codigo);
            return true;
        }
        return false;
    }
}
