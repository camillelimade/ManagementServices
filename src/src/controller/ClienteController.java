package controller;
import model.Cliente;
import model.Funcionario;
import model.Pessoa;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class ClienteController implements Gerenciavel<Cliente> {
    private final ArrayList<Cliente> clientes = new ArrayList<>();

    public boolean existeCpf (String cpf){
        for (Cliente c: clientes){
            if (c.getCpf().equalsIgnoreCase(cpf)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void cadastrar(Cliente clienteNovo) {
        clientes.add(clienteNovo);
        System.out.println("Cliente cadastrado com sucesso!");
    }
    @Override
    public void remover(int codigo) {
        boolean removido = clientes.removeIf(c -> c.getCodigo() == codigo);
        if (removido) {
            System.out.println("Cliente do código " + codigo + " removido com sucesso!");
        } else {
            System.out.println("Cliente não encontrado.");
        }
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
            c.apresentarDados();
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
